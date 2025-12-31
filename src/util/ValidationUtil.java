package util;

import java.time.LocalDate;

public class ValidationUtil {
    public static boolean isValidRentalDuration(LocalDate start, LocalDate end) {
        long days = java.time.temporal.ChronoUnit.DAYS.between(start, end) + 1;
        return days > 0 && days <= 30;
    }

    public static boolean isDepositWithinLimit(double totalDeposit, double limit) {
        return totalDeposit <= limit;
    }
}
