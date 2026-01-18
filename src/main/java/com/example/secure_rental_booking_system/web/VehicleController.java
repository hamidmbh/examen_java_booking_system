package com.example.secure_rental_booking_system.web;

import com.example.secure_rental_booking_system.dto.BookingResponse;
import com.example.secure_rental_booking_system.entity.Vehicle;
import com.example.secure_rental_booking_system.service.BookingService;
import com.example.secure_rental_booking_system.service.VehicleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;
    private final BookingService bookingService;

    public VehicleController(VehicleService vehicleService, BookingService bookingService) {
        this.vehicleService = vehicleService;
        this.bookingService = bookingService;
    }

    @GetMapping
    public List<Vehicle> list() {
        return vehicleService.list();
    }

    @GetMapping("/{id}")
    public Vehicle get(@PathVariable Long id) {
        return vehicleService.get(id);
    }

    // Endpoint spécialisé demandé : GET /api/vehicles/{id}/bookings
    @GetMapping("/{id}/bookings")
    public List<BookingResponse> bookings(@PathVariable Long id) {
        return bookingService.listByVehicle(id);
    }

    @PostMapping
    public Vehicle create(@RequestBody Vehicle v) {
        return vehicleService.create(v);
    }

    @PutMapping("/{id}")
    public Vehicle update(@PathVariable Long id, @RequestBody Vehicle v) {
        return vehicleService.update(id, v);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        vehicleService.delete(id);
    }

    @GetMapping("/most-expensive")
    public Vehicle mostExpensive() {
        return vehicleService.mostExpensive();
    }
}
