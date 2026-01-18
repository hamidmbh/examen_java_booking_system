package com.example.secure_rental_booking_system.dao;

import com.example.secure_rental_booking_system.entity.Booking;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BookingDao {

    @PersistenceContext
    private EntityManager em;

    public List<Booking> findBookingsByVehicle(Long vehicleId) {
        return em.createQuery("""
        SELECT b FROM Booking b
        JOIN FETCH b.vehicle v
        WHERE v.id = :vid
        ORDER BY b.bookingDate DESC
      """, Booking.class)
                .setParameter("vid", vehicleId)
                .getResultList();
    }
}
