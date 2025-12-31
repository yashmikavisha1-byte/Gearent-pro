package entity;

public class Equipment {
    private int equipmentId;
    private String brand;
    private String model;
    private int purchaseYear;
    private double basePrice;
    private double securityDeposit;
    private EquipmentStatus status;
    private Category category;
    private Branch branch;

    public Equipment() {}

    public Equipment(int equipmentId, String brand, String model, int purchaseYear,
                     double basePrice, double securityDeposit,
                     EquipmentStatus status, Category category, Branch branch) {
        this.equipmentId = equipmentId;
        this.brand = brand;
        this.model = model;
        this.purchaseYear = purchaseYear;
        this.basePrice = basePrice;
        this.securityDeposit = securityDeposit;
        this.status = status;
        this.category = category;
        this.branch = branch;
    }

    // --- Getters and Setters ---

    public int getEquipmentId() { return equipmentId; }
    public void setEquipmentId(int equipmentId) { this.equipmentId = equipmentId; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public int getPurchaseYear() { return purchaseYear; }
    public void setPurchaseYear(int purchaseYear) { this.purchaseYear = purchaseYear; }

    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }

    public double getSecurityDeposit() { return securityDeposit; }
    public void setSecurityDeposit(double securityDeposit) { this.securityDeposit = securityDeposit; }

    public EquipmentStatus getStatus() { return status; }
    public void setStatus(EquipmentStatus status) { this.status = status; }

    /**
     * FIXED: This method resolves the "Cannot read from unreadable property statusName" error.
     * The PropertyValueFactory("statusName") in InventoryController calls this method.
     */
    public String getStatusName() {
        return (status != null) ? status.name() : "UNKNOWN";
    }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public Branch getBranch() { return branch; }
    public void setBranch(Branch branch) { this.branch = branch; }

    @Override
    public String toString() {
        return brand + " " + model + " (" + equipmentId + ")";
    }
}