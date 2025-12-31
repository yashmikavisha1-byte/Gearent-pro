package entity;

import java.time.LocalDate;

public class Rental {
    private int rentalId;
    private Equipment equipment;
    private Customer customer;
    private Branch branch;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate actualReturnDate; // Matches SQL: actual_return_date
    private double securityDeposit;
    private double finalPayableAmount; // Matches SQL: final_amount

    // Matches SQL 'rental_status' (ACTIVE, OVERDUE, RETURNED)
    private String status;

    // Matches SQL 'payment_status' (PAID, UNPAID)
    private String paymentStatus;

    public Rental() {}

    public Rental(int rentalId, Equipment equipment, Customer customer, Branch branch,
                  LocalDate startDate, LocalDate endDate, LocalDate actualReturnDate,
                  double securityDeposit, double finalPayableAmount, String status, String paymentStatus) {
        this.rentalId = rentalId;
        this.equipment = equipment;
        this.customer = customer;
        this.branch = branch;
        this.startDate = startDate;
        this.endDate = endDate;
        this.actualReturnDate = actualReturnDate;
        this.securityDeposit = securityDeposit;
        this.finalPayableAmount = finalPayableAmount;
        this.status = status;
        this.paymentStatus = paymentStatus;
    }

    // --- Getters and Setters ---

    public int getRentalId() { return rentalId; }
    public void setRentalId(int rentalId) { this.rentalId = rentalId; }

    public Equipment getEquipment() { return equipment; }
    public void setEquipment(Equipment equipment) { this.equipment = equipment; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Branch getBranch() { return branch; }
    public void setBranch(Branch branch) { this.branch = branch; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public LocalDate getActualReturnDate() { return actualReturnDate; }
    public void setActualReturnDate(LocalDate actualReturnDate) { this.actualReturnDate = actualReturnDate; }

    public double getSecurityDeposit() { return securityDeposit; }
    public void setSecurityDeposit(double securityDeposit) { this.securityDeposit = securityDeposit; }

    public double getFinalPayableAmount() { return finalPayableAmount; }
    public void setFinalPayableAmount(double finalPayableAmount) { this.finalPayableAmount = finalPayableAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    /**
     * FIXED: Added these to resolve the "cannot find symbol" error in RentalController.
     * These map 'totalFee' used in logic to 'finalPayableAmount' used in SQL.
     */
    public double getTotalFee() {
        return finalPayableAmount;
    }

    public void setTotalFee(double totalFee) {
        this.finalPayableAmount = totalFee;
    }
}