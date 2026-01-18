package com.example.secure_rental_booking_system.repo;

import com.example.secure_rental_booking_system.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    @Query("""
    SELECT v FROM Vehicle v
    WHERE v.dailyRate = (SELECT MAX(v2.dailyRate) FROM Vehicle v2)
  """)
    Vehicle findMostExpensiveVehicle();
}
