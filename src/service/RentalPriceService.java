package service;

import entity.Rental;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class RentalPriceService {

    /**
     * Requirement: Calculate total amount based on GearRent Pro rules.
     * Logic: (Base Price * Factor * Weekend Multiplier) - Discounts.
     */
    public void calculateRentalTotal(Rental rental) {
        if (rental.getStartDate() == null || rental.getEndDate() == null) {
            throw new RuntimeException("Dates are missing. Please select Start and End dates.");
        }

        // 1. Calculate duration (Inclusive of start day)
        long days = ChronoUnit.DAYS.between(rental.getStartDate(), rental.getEndDate()) + 1;

        if (days <= 0) {
            throw new RuntimeException("End date must be after the start date.");
        }
        if (days > 30) {
            throw new RuntimeException("Maximum rental duration is 30 days.");
        }

        double basePrice = rental.getEquipment().getBasePrice();
        double factor = rental.getEquipment().getCategory().getBasePriceFactor();
        double weekendMultiplier = rental.getEquipment().getCategory().getWeekendMultiplier();

        double total = 0;
        LocalDate current = rental.getStartDate();

        // 2. Loop through each day to check for weekends
        for (int i = 0; i < days; i++) {
            double dailyPrice = basePrice * factor;

            // Apply weekend multiplier (e.g., 1.2x) if day is SATURDAY or SUNDAY
            if (current.getDayOfWeek() == DayOfWeek.SATURDAY || current.getDayOfWeek() == DayOfWeek.SUNDAY) {
                dailyPrice = dailyPrice * weekendMultiplier;
            }

            total = total + dailyPrice;
            current = current.plusDays(1);
        }

        // 3. Requirement: Apply 10% Long-rental discount if duration >= 7 days
        if (days >= 7) {
            total = total * 0.90;
        }


        rental.setFinalPayableAmount(total);
    }
}