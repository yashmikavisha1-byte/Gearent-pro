package service;

import dao.RentalDAO;
import entity.Rental;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class RentalService {
    private final RentalDAO rentalDAO = new RentalDAO();

    /**
     * Requirement: Daily Price = Base * Factor * Weekend Multiplier (1.2x)
     * Plus 10% discount for rentals >= 7 days.
     */
    public double calculateRentalTotal(Rental rental) {
        if (rental.getEquipment() == null || rental.getStartDate() == null || rental.getEndDate() == null) {
            return 0.0;
        }

        LocalDate start = rental.getStartDate();
        LocalDate end = rental.getEndDate();

        // Prevent calculation if end date is before start date
        if (end.isBefore(start)) {
            return 0.0;
        }

        double basePrice = rental.getEquipment().getBasePrice();

        // FIXED: Using getBasePriceFactor() to match the Category entity naming
        double factor = rental.getEquipment().getCategory().getBasePriceFactor();

        double total = 0;
        long days = ChronoUnit.DAYS.between(start, end) + 1;

        for (LocalDate date = start; !date.isAfter(end); date = date.plusDays(1)) {
            double dailyRate = basePrice * factor;

            // Applying the 1.2x weekend multiplier (Requirement: Saturday/Sunday)
            if (date.getDayOfWeek() == DayOfWeek.SATURDAY || date.getDayOfWeek() == DayOfWeek.SUNDAY) {
                dailyRate *= 1.2;
            }
            total += dailyRate;
        }

        // Applying the 10% discount for long-term rentals (>= 7 days)
        if (days >= 7) {
            total *= 0.90;
        }
        return total;
    }

    public boolean createRental(Rental rental) {
        // Validation: Security Deposit Limit (LKR 500,000)
        double currentDeposits = rentalDAO.getCustomerActiveDepositTotal(rental.getCustomer().getCustomerId());
        double newDeposit = rental.getEquipment().getSecurityDeposit();

        if ((currentDeposits + newDeposit) > 500000) {
            throw new RuntimeException("Customer has exceeded the LKR 500,000 security deposit limit. " +
                    "Current: LKR " + currentDeposits);
        }

        // Validation: Maximum Duration Limit (30 days)
        long days = ChronoUnit.DAYS.between(rental.getStartDate(), rental.getEndDate());
        if (days > 30) {
            throw new RuntimeException("Rental duration cannot exceed 30 days.");
        }

        if (days < 0) {
            throw new RuntimeException("End date cannot be before start date.");
        }

        // Transactions are handled in the DAO
        return rentalDAO.saveRentalWithTransaction(rental);
    }

    public List<Rental> getAllRentals() {
        return rentalDAO.getAll();
    }

    public List<Rental> getAll() {
        return rentalDAO.getAll();
    }
}