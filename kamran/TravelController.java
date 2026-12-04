package kamran;

import deniz.CurrencyService;
import deniz.TravelRecommendationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Arrays;
import java.util.List;

/**
 * Owner: Kamran (Backend Controller)
 *
 * Purpose: Handles HTTP requests for Costway.
 * Every city in the list is available both as Origin (From) and Destination (To).
 */
@Controller
public class TravelController {

    private static final List<String> ALL_CITIES = Arrays.asList(
            "Baku, Azerbaijan",
            "Istanbul, Turkey",
            "Tbilisi, Georgia",
            "Moscow, Russia",
            "London, United Kingdom",
            "Berlin, Germany",
            "Paris, France",
            "Rome, Italy",
            "Barcelona, Spain",
            "Dubai, UAE",
            "New York, USA",
            "Tokyo, Japan",
            "Kyoto, Japan",
            "Bali, Indonesia",
            "Riyadh, Saudi Arabia",
            "Seoul, South Korea"
    );

    private static final List<String> AVAILABLE_HOBBIES = Arrays.asList(
            "History & Culture",
            "Food & Gastronomy",
            "Nature & Hiking",
            "Art & Museums",
            "Shopping & Nightlife",
            "Beach & Relaxation"
    );

    private final TravelRecommendationService recommendationService;
    private final CurrencyService currencyService;

    public TravelController(TravelRecommendationService recommendationService,
                            CurrencyService currencyService) {
        this.recommendationService = recommendationService;
        this.currencyService = currencyService;
    }

    @GetMapping("/")
    public String showHomePage(Model model) {
        model.addAttribute("travelRequest", new TravelRequest());
        populateFormOptions(model);
        return "index";
    }

    @PostMapping("/plan")
    public String generateTravelPlan(@ModelAttribute("travelRequest") TravelRequest request, Model model) {
        if (request.getOrigin() == null || request.getOrigin().trim().isEmpty()) {
            model.addAttribute("errorMessage", "Please select where you are traveling from.");
            populateFormOptions(model);
            return "index";
        }
        if (request.getDestination() != null && request.getDestination().equalsIgnoreCase(request.getOrigin())) {
            model.addAttribute("errorMessage", "Origin and destination cannot be the same city. Please pick a different destination.");
            populateFormOptions(model);
            return "index";
        }
        if (request.getDays() < 1 || request.getDays() > 30) {
            model.addAttribute("errorMessage", "Please choose a trip duration between 1 and 30 days.");
            populateFormOptions(model);
            return "index";
        }
        if (request.getBudget() <= 0) {
            model.addAttribute("errorMessage", "Please enter a valid positive budget.");
            populateFormOptions(model);
            return "index";
        }

        TravelPlan plan = recommendationService.generatePlan(request);

        model.addAttribute("request", request);
        model.addAttribute("plan", plan);
        return "result";
    }

    private void populateFormOptions(Model model) {
        model.addAttribute("availableOrigins", ALL_CITIES);
        model.addAttribute("availableDestinations", ALL_CITIES);
        model.addAttribute("availableHobbies", AVAILABLE_HOBBIES);
        model.addAttribute("availableCurrencies", currencyService.getSupportedCurrencies());
    }
}
