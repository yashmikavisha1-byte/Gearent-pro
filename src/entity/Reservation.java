package entity;

import java.time.LocalDate;

public class Reservation {
    private int reservationId;
    private Equipment equipment;
    private Customer customer;
    private Branch branch;
    private LocalDate startDate;
    private LocalDate endDate;
    private RentalStatus status; // RESERVED / CANCELLED / CONVERTED
}
