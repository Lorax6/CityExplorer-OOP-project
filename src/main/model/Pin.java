package model;

//Represents a location/ pin on a map with attributes name,rating, category and visited status
public class Pin {
    private String name;
    private double rating;
    private Category category;
    private boolean hasVisited;

    // REQUIRES: non-empty string for name
    // EFFECTS: Constructs a location with name, category, visited status and a rating of 0
    public Pin(String name, Category category, boolean visited) {

        this.name = name;
        this.category = category;
        this.hasVisited = visited;
        this.rating = 0.0;
    }


    public String getName() {
        return name;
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

    public void setRating(double rating) {
        this.rating = rating;
    }

    public double getRating() {
        return rating;
    }
}
