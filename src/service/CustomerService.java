package service;

import dao.RentalDAO;
import java.sql.SQLException;

public class CustomerService {

    private final RentalDAO rentalDAO = new RentalDAO();

    /**
     * Checks if a customer is eligible to rent more equipment.
     * Business Rule: Total active security deposits cannot exceed 500,000 LKR.
     * * FIXED: Changed method call to getCustomerActiveDepositTotal to match RentalDAO.
     */
    public boolean isEligibleForRental(int customerId) {
        try {
            // This now correctly references the method name defined in your RentalDAO
            double currentDepositTotal = rentalDAO.getCustomerActiveDepositTotal(customerId);

            double depositLimit = 500000.00;

            return currentDepositTotal < depositLimit;

        } catch (Exception e) {
            e.printStackTrace();
            // Default to false if there is an error to prevent unauthorized rentals
            return false;
        }
    }

    /**
     * Helper method to get the current total deposit for display in the UI.
     */
    public double getCurrentDepositAmount(int customerId) {
        return rentalDAO.getCustomerActiveDepositTotal(customerId);
    }
}