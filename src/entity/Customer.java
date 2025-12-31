package entity;

public class Customer {
    private int customerId;
    private String name;
    private String nicPassport;
    private String contact;
    private String email;
    private String address;
    private MembershipType membershipType;
    private double currentDepositTotal;

    public Customer() {}

    public Customer(int customerId, String name, String nicPassport, String contact,
                    String email, String address, MembershipType membershipType) {
        this.customerId = customerId;
        this.name = name;
        this.nicPassport = nicPassport;
        this.contact = contact;
        this.email = email;
        this.address = address;
        this.membershipType = membershipType;
        this.currentDepositTotal = 0.0;
    }

    // --- Getters and Setters ---

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    // Matches PropertyValueFactory("nicPassport")
    public String getNicPassport() { return nicPassport; }
    public void setNicPassport(String nicPassport) { this.nicPassport = nicPassport; }

    // Alias to support legacy controller calls if necessary
    public String getNic() { return nicPassport; }

    // Matches PropertyValueFactory("contact")
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    /**
     * Helper for TableView column mapping.
     * Matches PropertyValueFactory("membershipLevel") if you use that.
     */
    public String getMembershipLevel() {
        return (membershipType != null) ? membershipType.name() : "REGULAR";
    }

    public MembershipType getMembershipType() { return membershipType; }
    public void setMembershipType(MembershipType membershipType) { this.membershipType = membershipType; }

    public double getCurrentDepositTotal() { return currentDepositTotal; }
    public void setCurrentDepositTotal(double currentDepositTotal) { this.currentDepositTotal = currentDepositTotal; }

    @Override
    public String toString() {
        return name + " (ID: " + customerId + ")";
    }
}