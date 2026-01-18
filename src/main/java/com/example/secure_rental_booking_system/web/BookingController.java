package com.example.secure_rental_booking_system.web;

import com.example.secure_rental_booking_system.dto.BookingCreateRequest;
import com.example.secure_rental_booking_system.dto.BookingResponse;
import com.example.secure_rental_booking_system.service.BookingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public BookingResponse create(@RequestBody BookingCreateRequest req) {
        return bookingService.create(req);
    }

    @GetMapping("/{id}")
    public BookingResponse get(@PathVariable Long id) {
        return bookingService.get(id);
    }
}
