package com.example.secure_rental_booking_system.service;

import com.example.secure_rental_booking_system.dao.BookingDao;
import com.example.secure_rental_booking_system.dto.BookingCreateRequest;
import com.example.secure_rental_booking_system.dto.BookingResponse;
import com.example.secure_rental_booking_system.entity.Booking;
import com.example.secure_rental_booking_system.entity.Vehicle;
import com.example.secure_rental_booking_system.exception.BusinessException;
import com.example.secure_rental_booking_system.exception.NotFoundException;
import com.example.secure_rental_booking_system.repo.BookingRepository;
import com.example.secure_rental_booking_system.repo.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final VehicleRepository vehicleRepository;
    private final VehicleService vehicleService;
    private final BookingDao bookingDao;

    public BookingService(BookingRepository bookingRepository,
                          VehicleRepository vehicleRepository,
                          VehicleService vehicleService,
                          BookingDao bookingDao) {
        this.bookingRepository = bookingRepository;
        this.vehicleRepository = vehicleRepository;
        this.vehicleService = vehicleService;
        this.bookingDao = bookingDao;
    }

    @Transactional
    public BookingResponse create(BookingCreateRequest req) {
        if (req.vehicleId == null) throw new BusinessException("vehicleId is required");
        if (req.clientName == null || req.clientName.isBlank()) throw new BusinessException("clientName is required");
        if (req.bookingDate == null) throw new BusinessException("bookingDate is required");
        if (req.numberOfDays == null || req.numberOfDays <= 0) throw new BusinessException("numberOfDays must be > 0");

        Vehicle v = vehicleService.get(req.vehicleId);

        // Availability Guard (required)
        if (Boolean.FALSE.equals(v.getAvailable())) {
            throw new BusinessException("Vehicle is not available for booking (vehicleId=" + v.getId() + ")");
        }

        Booking b = new Booking();
        b.setClientName(req.clientName);
        b.setBookingDate(req.bookingDate);
        b.setNumberOfDays(req.numberOfDays);
        b.setVehicle(v);

        Booking saved = bookingRepository.save(b);

        // optional: set unavailable after booking
        v.setAvailable(false);
        vehicleRepository.save(v);

        return toResponse(saved, v);
    }

    @Transactional(readOnly = true)
    public BookingResponse get(Long bookingId) {
        Booking b = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new NotFoundException("Booking not found: " + bookingId));

        Vehicle v = b.getVehicle();
        return toResponse(b, v);
    }

    // ✅ MODIFIED: map each booking using its own vehicle
    @Transactional(readOnly = true)
    public List<BookingResponse> listByVehicle(Long vehicleId) {
        return bookingDao.findBookingsByVehicle(vehicleId)
                .stream()
                .map(b -> toResponse(b, b.getVehicle()))
                .toList();
    }

    // ✅ MODIFIED: fill brand/model
    private BookingResponse toResponse(Booking b, Vehicle v) {
        BookingResponse r = new BookingResponse();
        r.id = b.getId();
        r.clientName = b.getClientName();
        r.bookingDate = b.getBookingDate();
        r.numberOfDays = b.getNumberOfDays();

        r.vehicleId = v.getId();
        r.vehicleBrand = v.getBrand();   // ✅ NEW
        r.vehicleModel = v.getModel();   // ✅ NEW

        r.dailyRate = v.getDailyRate();
        r.totalPrice = v.getDailyRate().multiply(BigDecimal.valueOf(b.getNumberOfDays()));
        return r;
    }
}