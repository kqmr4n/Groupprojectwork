package deniz;

/**
 * Owner: Deniz (Data Handling & Recommendation Models)
 *
 * Purpose: Represents a single recommended item (a Hotel, a Restaurant, or a Must-Visit Place).
 * Keeping all three in one reusable class avoids duplicate code and makes Thymeleaf rendering simple.
 */
public class RecommendationItem {

    private String name;
    private String category;
    private String priceInfo;
    private String description;
    private String budgetTier;
    private String hobbyTag;

    public RecommendationItem() {
    }

    public RecommendationItem(String name, String category, String priceInfo,
                              String description, String budgetTier, String hobbyTag) {
        this.name = name;
        this.category = category;
        this.priceInfo = priceInfo;
        this.description = description;
        this.budgetTier = budgetTier;
        this.hobbyTag = hobbyTag;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getPriceInfo() { return priceInfo; }
    public void setPriceInfo(String priceInfo) { this.priceInfo = priceInfo; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getBudgetTier() { return budgetTier; }
    public void setBudgetTier(String budgetTier) { this.budgetTier = budgetTier; }

    public String getHobbyTag() { return hobbyTag; }
    public void setHobbyTag(String hobbyTag) { this.hobbyTag = hobbyTag; }
}
