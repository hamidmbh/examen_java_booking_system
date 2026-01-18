package com.example.secure_rental_booking_system.repo;

import com.example.secure_rental_booking_system.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {}
