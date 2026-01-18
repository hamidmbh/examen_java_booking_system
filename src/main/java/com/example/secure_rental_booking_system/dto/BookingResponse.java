package com.example.secure_rental_booking_system.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class BookingResponse {
    public Long id;
    public String clientName;
    public LocalDate bookingDate;
    public Integer numberOfDays;

    public Long vehicleId;
    public String vehicleBrand;
    public String vehicleModel;

    public BigDecimal dailyRate;
    public BigDecimal totalPrice;
}
