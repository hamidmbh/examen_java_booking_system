package com.example.secure_rental_booking_system.service;

import com.example.secure_rental_booking_system.entity.Vehicle;
import com.example.secure_rental_booking_system.exception.NotFoundException;
import com.example.secure_rental_booking_system.repo.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> list() {
        return vehicleRepository.findAll();
    }

    public Vehicle get(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Vehicle not found: " + id));
    }

    public Vehicle create(Vehicle v) {
        v.setId(null);
        return vehicleRepository.save(v);
    }

    public Vehicle update(Long id, Vehicle patch) {
        Vehicle v = get(id);
        v.setBrand(patch.getBrand());
        v.setModel(patch.getModel());
        v.setDailyRate(patch.getDailyRate());
        v.setAvailable(patch.getAvailable());
        return vehicleRepository.save(v);
    }

    public void delete(Long id) {
        Vehicle v = get(id);
        vehicleRepository.delete(v);
    }

    public Vehicle mostExpensive() {
        Vehicle v = vehicleRepository.findMostExpensiveVehicle();
        if (v == null) throw new NotFoundException("No vehicles in fleet");
        return v;
    }
}
