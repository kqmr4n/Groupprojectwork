package kamran;

import deniz.RecommendationItem;

import java.util.ArrayList;
import java.util.List;

/**
 * Owner: Kamran (Request/Response Models)
 *
 * Purpose: Represents the complete generated travel plan sent to the result.html page.
 * All monetary values (dailyBudget, estimatedHotelCost, etc.) are converted to the user's chosen currency.
 */
public class TravelPlan {

    private String origin;
    private String destinationName;
    private String destinationCountry;
    private String summary;
    private String budgetTier;
    private String currency;
    private String currencySymbol;
    private double dailyBudget;
    private String generationSource;

    private double estimatedHotelCost;
    private double estimatedFoodCost;
    private double estimatedActivityCost;

    private List<RecommendationItem> hotels = new ArrayList<>();
    private List<RecommendationItem> restaurants = new ArrayList<>();
    private List<RecommendationItem> mustVisitPlaces = new ArrayList<>();
    private List<String> dailyItinerary = new ArrayList<>();

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getDestinationName() { return destinationName; }
    public void setDestinationName(String destinationName) { this.destinationName = destinationName; }

    public String getDestinationCountry() { return destinationCountry; }
    public void setDestinationCountry(String destinationCountry) { this.destinationCountry = destinationCountry; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public String getBudgetTier() { return budgetTier; }
    public void setBudgetTier(String budgetTier) { this.budgetTier = budgetTier; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getCurrencySymbol() { return currencySymbol; }
    public void setCurrencySymbol(String currencySymbol) { this.currencySymbol = currencySymbol; }

    public double getDailyBudget() { return dailyBudget; }
    public void setDailyBudget(double dailyBudget) { this.dailyBudget = dailyBudget; }

    public String getGenerationSource() { return generationSource; }
    public void setGenerationSource(String generationSource) { this.generationSource = generationSource; }

    public double getEstimatedHotelCost() { return estimatedHotelCost; }
    public void setEstimatedHotelCost(double estimatedHotelCost) { this.estimatedHotelCost = estimatedHotelCost; }

    public double getEstimatedFoodCost() { return estimatedFoodCost; }
    public void setEstimatedFoodCost(double estimatedFoodCost) { this.estimatedFoodCost = estimatedFoodCost; }

    public double getEstimatedActivityCost() { return estimatedActivityCost; }
    public void setEstimatedActivityCost(double estimatedActivityCost) { this.estimatedActivityCost = estimatedActivityCost; }

    public List<RecommendationItem> getHotels() { return hotels; }
    public void setHotels(List<RecommendationItem> hotels) { this.hotels = hotels; }

    public List<RecommendationItem> getRestaurants() { return restaurants; }
    public void setRestaurants(List<RecommendationItem> restaurants) { this.restaurants = restaurants; }

    public List<RecommendationItem> getMustVisitPlaces() { return mustVisitPlaces; }
    public void setMustVisitPlaces(List<RecommendationItem> mustVisitPlaces) { this.mustVisitPlaces = mustVisitPlaces; }

    public List<String> getDailyItinerary() { return dailyItinerary; }
    public void setDailyItinerary(List<String> dailyItinerary) { this.dailyItinerary = dailyItinerary; }
}
