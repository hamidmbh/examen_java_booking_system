package com.example.secure_rental_booking_system.dto;

import java.time.LocalDate;

public class BookingCreateRequest {
    public String clientName;
    public LocalDate bookingDate;
    public Integer numberOfDays;
    public Long vehicleId;
}
