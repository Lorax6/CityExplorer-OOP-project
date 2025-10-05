package model;

public class Pin {
    private String name;
    private int pricing;
    private double rating;
    private Category category;
    private boolean hasVisited;

    // REQUIRES: non-empty string for name, Enum type Category
    // EFFECTS: Constructs a location with name, category and not visited
    public Pin(String name, Category category) {
        this.name = name;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setPricing(int pricing) {
        this.pricing = pricing;
    }

    public int getPricing() {
        return pricing;
    }

    public void setVisitied(boolean visited) {
        this.hasVisited = visited;
    }

    public boolean getVisited() {
        return hasVisited;
    }

    public void setCategory(Category type) {
        this.category = type;
    }

    public Category getCategory() {
        return category;
    }
}
