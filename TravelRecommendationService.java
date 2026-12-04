package deniz;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import kamran.TravelPlan;
import kamran.TravelRequest;
import deniz.CurrencyService.CurrencyInfo;
import deniz.DestinationDataRepository.DestinationProfile;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Owner: Deniz (Travel Recommendation & AI Service Logic)
 *
 * Purpose: Core business logic that turns a TravelRequest into a personalized TravelPlan.
 * Supports:
 * - Explicit destination selection (e.g., Baku -> Istanbul) OR automatic AI/Smart pick ("AUTO")
 * - Full multi-currency conversion via CurrencyService
 * - Hybrid Gemini AI REST API + Smart Rule-Based Fallback Engine
 */
@Service
public class TravelRecommendationService {

    private final DestinationDataRepository repository;
    private final CurrencyService currencyService;
    private final ObjectMapper objectMapper;
    private final HttpClient httpClient;

    @Value("${gemini.api.key:}")
    private String geminiApiKey;

    @Value("${gemini.api.model:gemini-2.5-flash}")
    private String geminiModel;

    public TravelRecommendationService(DestinationDataRepository repository,
                                       CurrencyService currencyService) {
        this.repository = repository;
        this.currencyService = currencyService;
        this.objectMapper = new ObjectMapper();
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    public TravelPlan generatePlan(TravelRequest request) {
        CurrencyInfo currencyInfo = currencyService.getCurrencyInfo(request.getCurrency());

        // Convert total budget to USD so tier classification is fair across all currencies
        double budgetInUsd = currencyService.toUsd(request.getBudget(), currencyInfo.getCode());
        double dailyBudgetUsd = budgetInUsd / request.getDays();
        String budgetTier = classifyBudgetTier(dailyBudgetUsd);

        double dailyBudgetLocal = Math.round((request.getBudget() / request.getDays()) * 100.0) / 100.0;

        if (geminiApiKey != null && !geminiApiKey.trim().isEmpty()) {
            TravelPlan aiPlan = tryGenerateWithGemini(request, dailyBudgetLocal, budgetTier, currencyInfo);
            if (aiPlan != null) {
                return aiPlan;
            }
        }

        return generateSmartRuleBasedPlan(request, dailyBudgetLocal, budgetTier, currencyInfo);
    }

    private String classifyBudgetTier(double dailyBudgetUsd) {
        if (dailyBudgetUsd < 100) {
            return "Budget-Friendly";
        } else if (dailyBudgetUsd <= 250) {
            return "Mid-Range";
        } else {
            return "Luxury";
        }
    }

    private TravelPlan tryGenerateWithGemini(TravelRequest request, double dailyBudgetLocal,
                                             String budgetTier, CurrencyInfo currencyInfo) {
        try {
            String hobbiesText = buildHobbiesText(request);
            String targetInstruction = (request.getDestination() != null && !"AUTO".equals(request.getDestination()))
                    ? "The traveler specifically wants to visit " + request.getDestination() + "."
                    : "Recommend ONE ideal destination (different from their origin).";

            String prompt = String.format(
                    "You are a helpful travel planner. A traveler is departing from %s for %d days with a total budget of %.0f %s (%s). " +
                    "%s Their hobbies/interests are: %s. " +
                    "Return ONLY valid JSON (no markdown fences) with this exact structure: " +
                    "{\"destinationName\":\"City\",\"destinationCountry\":\"Country\",\"summary\":\"2-sentence explanation\",\"hotels\":[{\"name\":\"...\",\"category\":\"...\",\"priceInfo\":\".../night\",\"description\":\"...\"}],\"restaurants\":[{\"name\":\"...\",\"category\":\"...\",\"priceInfo\":\"...\",\"description\":\"...\"}],\"mustVisitPlaces\":[{\"name\":\"...\",\"category\":\"...\",\"priceInfo\":\"...\",\"description\":\"...\"}],\"dailyItinerary\":[\"Day 1: ...\",\"Day 2: ...\"]}. " +
                    "Use %s (%s) for all priceInfo values. Provide 2 hotels, 3 restaurants, 3 must-visit places, and exactly %d items in dailyItinerary.",
                    request.getOrigin(), request.getDays(), request.getBudget(), currencyInfo.getCode(), budgetTier,
                    targetInstruction, hobbiesText, currencyInfo.getCode(), currencyInfo.getSymbol(), request.getDays()
            );

            String requestBody = objectMapper.writeValueAsString(
                    java.util.Map.of("contents", List.of(
                            java.util.Map.of("parts", List.of(
                                    java.util.Map.of("text", prompt)
                            ))
                    ))
            );

            String endpoint = "https://generativelanguage.googleapis.com/v1beta/models/"
                    + geminiModel + ":generateContent?key=" + geminiApiKey.trim();

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(endpoint))
                    .header("Content-Type", "application/json")
                    .timeout(Duration.ofSeconds(20))
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                return null;
            }

            JsonNode root = objectMapper.readTree(response.body());
            String generatedText = root.path("candidates").get(0)
                    .path("content").path("parts").get(0)
                    .path("text").asText();
            generatedText = generatedText.replace("```json", "").replace("```", "").trim();

            TravelPlan plan = objectMapper.readValue(generatedText, TravelPlan.class);
            plan.setOrigin(request.getOrigin());
            plan.setCurrency(currencyInfo.getCode());
            plan.setCurrencySymbol(currencyInfo.getSymbol());
            plan.setBudgetTier(budgetTier);
            plan.setDailyBudget(dailyBudgetLocal);
            plan.setGenerationSource("Gemini AI (" + geminiModel + ")");
            applyBudgetBreakdown(plan, request.getBudget());
            return plan;

        } catch (Exception e) {
            System.err.println("Gemini API call failed, falling back to Rule-Based Engine: " + e.getMessage());
            return null;
        }
    }

    private TravelPlan generateSmartRuleBasedPlan(TravelRequest request, double dailyBudgetLocal,
                                                  String budgetTier, CurrencyInfo currencyInfo) {
        DestinationProfile selectedDestination = resolveDestination(request, budgetTier);

        TravelPlan plan = new TravelPlan();
        plan.setOrigin(request.getOrigin());
        plan.setDestinationName(selectedDestination.getCity());
        plan.setDestinationCountry(selectedDestination.getCountry());
        plan.setBudgetTier(budgetTier);
        plan.setCurrency(currencyInfo.getCode());
        plan.setCurrencySymbol(currencyInfo.getSymbol());
        plan.setDailyBudget(dailyBudgetLocal);
        plan.setGenerationSource("Smart Rule-Based Engine");

        String hobbiesText = buildHobbiesText(request);
        plan.setSummary(String.format(
                "Route: %s -> %s, %s (%d days). On a %s budget (~%s%.0f/day), this trip is tailored to your interest in %s. %s",
                request.getOrigin(), selectedDestination.getCity(), selectedDestination.getCountry(),
                request.getDays(), budgetTier, currencyInfo.getSymbol(), dailyBudgetLocal,
                hobbiesText, selectedDestination.getTagline()
        ));

        plan.setHotels(convertItemPrices(
                filterAndSortItems(selectedDestination.getHotels(), budgetTier, request.getHobbies(), 2),
                currencyInfo.getCode()));
        plan.setRestaurants(convertItemPrices(
                filterAndSortItems(selectedDestination.getRestaurants(), budgetTier, request.getHobbies(), 3),
                currencyInfo.getCode()));
        plan.setMustVisitPlaces(convertItemPrices(
                filterAndSortItems(selectedDestination.getPlaces(), budgetTier, request.getHobbies(), 3),
                currencyInfo.getCode()));

        applyBudgetBreakdown(plan, request.getBudget());
        plan.setDailyItinerary(buildDailyItinerary(selectedDestination, plan, request.getDays()));

        return plan;
    }

    /**
     * Uses the user's chosen destination if specified, or scores all destinations if "AUTO".
     */
    private DestinationProfile resolveDestination(TravelRequest request, String budgetTier) {
        List<DestinationProfile> all = repository.getAllDestinations();

        if (request.getDestination() != null && !"AUTO".equals(request.getDestination())) {
            String target = request.getDestination().toLowerCase();
            for (DestinationProfile profile : all) {
                if (target.contains(profile.getCity().toLowerCase())) {
                    return profile;
                }
            }
        }

        DestinationProfile best = all.get(0);
        int highestScore = -1;
        String originLower = request.getOrigin().toLowerCase();

        for (DestinationProfile profile : all) {
            if (originLower.contains(profile.getCity().toLowerCase())) {
                continue;
            }
            int score = 0;
            if (profile.getSupportedTiers().contains(budgetTier)) {
                score += 2;
            }
            if (request.getHobbies() != null) {
                for (String hobby : request.getHobbies()) {
                    if (profile.getBestForHobbies().contains(hobby)) {
                        score += 3;
                    }
                }
            }
            if (score > highestScore) {
                highestScore = score;
                best = profile;
            }
        }
        return best;
    }

    private List<RecommendationItem> convertItemPrices(List<RecommendationItem> items, String currencyCode) {
        List<RecommendationItem> converted = new ArrayList<>();
        for (RecommendationItem item : items) {
            converted.add(new RecommendationItem(
                    item.getName(),
                    item.getCategory(),
                    currencyService.convertUsdPriceText(item.getPriceInfo(), currencyCode),
                    item.getDescription(),
                    item.getBudgetTier(),
                    item.getHobbyTag()
            ));
        }
        return converted;
    }

    private List<RecommendationItem> filterAndSortItems(List<RecommendationItem> items, String budgetTier,
                                                        List<String> hobbies, int limit) {
        List<RecommendationItem> sorted = new ArrayList<>(items);
        sorted.sort((a, b) -> Integer.compare(
                scoreItem(b, budgetTier, hobbies),
                scoreItem(a, budgetTier, hobbies)
        ));
        return sorted.subList(0, Math.min(limit, sorted.size()));
    }

    private int scoreItem(RecommendationItem item, String budgetTier, List<String> hobbies) {
        int score = 0;
        if (budgetTier.equals(item.getBudgetTier())) {
            score += 3;
        }
        if (hobbies != null && hobbies.contains(item.getHobbyTag())) {
            score += 2;
        }
        return score;
    }

    private void applyBudgetBreakdown(TravelPlan plan, double totalBudget) {
        plan.setEstimatedHotelCost(Math.round(totalBudget * 0.50));
        plan.setEstimatedFoodCost(Math.round(totalBudget * 0.30));
        plan.setEstimatedActivityCost(Math.round(totalBudget * 0.20));
    }

    private List<String> buildDailyItinerary(DestinationProfile dest, TravelPlan plan, int days) {
        List<String> itinerary = new ArrayList<>();
        List<RecommendationItem> places = plan.getMustVisitPlaces();
        List<RecommendationItem> restaurants = plan.getRestaurants();

        for (int day = 1; day <= days; day++) {
            if (day == 1) {
                String hotelName = plan.getHotels().isEmpty() ? "your hotel" : plan.getHotels().get(0).getName();
                String firstRest = restaurants.isEmpty() ? "a local cafe" : restaurants.get(0).getName();
                itinerary.add("Day 1: Depart from " + plan.getOrigin() + ", arrive in " + dest.getCity() +
                        ", check into " + hotelName + ", and enjoy dinner at " + firstRest + ".");
            } else if (day == days) {
                itinerary.add("Day " + day + ": Enjoy breakfast, pick up local souvenirs, " +
                        "and head to the airport/station for your return to " + plan.getOrigin() + ".");
            } else {
                RecommendationItem place = places.get((day - 2) % places.size());
                RecommendationItem rest = restaurants.get((day - 1) % restaurants.size());
                itinerary.add("Day " + day + ": Explore " + place.getName() + " (" + place.getCategory() + ") " +
                        "and enjoy a meal at " + rest.getName() + ".");
            }
        }
        return itinerary;
    }

    private String buildHobbiesText(TravelRequest request) {
        List<String> combined = new ArrayList<>();
        if (request.getHobbies() != null) {
            combined.addAll(request.getHobbies());
        }
        if (request.getCustomInterest() != null && !request.getCustomInterest().trim().isEmpty()) {
            combined.add(request.getCustomInterest().trim());
        }
        return combined.isEmpty() ? "general sightseeing" : String.join(", ", combined);
    }
}
