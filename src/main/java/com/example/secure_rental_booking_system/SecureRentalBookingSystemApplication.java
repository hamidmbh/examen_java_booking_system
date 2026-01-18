package com.example.secure_rental_booking_system;

import com.example.secure_rental_booking_system.entity.Vehicle;
import com.example.secure_rental_booking_system.repo.VehicleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class SecureRentalBookingSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(SecureRentalBookingSystemApplication.class, args);
    }

    @Bean
    CommandLineRunner seed(VehicleRepository vehicleRepository) {
        return args -> {
            if (vehicleRepository.count() == 0) {
                vehicleRepository.save(new Vehicle(null, "Toyota", "Corolla", new BigDecimal("300.00"), true));
                vehicleRepository.save(new Vehicle(null, "BMW", "X5", new BigDecimal("900.00"), true));
                vehicleRepository.save(new Vehicle(null, "Dacia", "Logan", new BigDecimal("200.00"), false));
            }
        };
    }
}
