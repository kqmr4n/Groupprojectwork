package kamran;

import java.util.ArrayList;
import java.util.List;

/**
 * Owner: Kamran (Request/Response Models)
 *
 * Purpose: Represents the user's input from the HTML form.
 * Now includes:
 * - origin (selected from dropdown)
 * - destination (selected from dropdown, or "AUTO" for AI/Smart pick)
 * - currency (selected from dropdown, e.g., "USD", "AZN", "EUR", "TRY")
 * - budget (in the selected currency)
 * - days (trip duration)
 * - hobbies (selected checkboxes)
 */
public class TravelRequest {

    private String origin;
    private String destination;
    private String currency;
    private double budget;
    private int days;
    private List<String> hobbies = new ArrayList<>();
    private String customInterest;

    public TravelRequest() {
        this.origin = "Baku, Azerbaijan";
        this.destination = "AUTO";
        this.currency = "USD";
        this.budget = 1000;
        this.days = 4;
    }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }

    public int getDays() { return days; }
    public void setDays(int days) { this.days = days; }

    public List<String> getHobbies() { return hobbies; }
    public void setHobbies(List<String> hobbies) { this.hobbies = hobbies; }

    public String getCustomInterest() { return customInterest; }
    public void setCustomInterest(String customInterest) { this.customInterest = customInterest; }
}
