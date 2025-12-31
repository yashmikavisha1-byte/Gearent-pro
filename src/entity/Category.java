package entity;

public class Category {
    private int categoryId;
    private String name;
    private String description;
    private double basePriceFactor;
    private double weekendMultiplier;
    private double lateFee;
    private boolean active;

    public Category() {}

    // 7-parameter constructor
    public Category(int categoryId, String name, String description, double basePriceFactor, double weekendMultiplier, double lateFee, boolean active) {
        this.categoryId = categoryId;
        this.name = name;
        this.description = description;
        this.basePriceFactor = basePriceFactor;
        this.weekendMultiplier = weekendMultiplier;
        this.lateFee = lateFee;
        this.active = active;
    }

    // 6-parameter constructor for easier instantiation
    public Category(int categoryId, String name, String description, double basePriceFactor, double weekendMultiplier, double lateFee) {
        this(categoryId, name, description, basePriceFactor, weekendMultiplier, lateFee, true);
    }

    // Getters and Setters
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    // FIXED: Added getPriceFactor() to match the call in RentalService
    public double getPriceFactor() { return basePriceFactor; }

    public double getBasePriceFactor() { return basePriceFactor; }
    public void setBasePriceFactor(double basePriceFactor) { this.basePriceFactor = basePriceFactor; }
    public double getWeekendMultiplier() { return weekendMultiplier; }
    public void setWeekendMultiplier(double weekendMultiplier) { this.weekendMultiplier = weekendMultiplier; }
    public double getLateFee() { return lateFee; }
    public void setLateFee(double lateFee) { this.lateFee = lateFee; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return name;
    }
}