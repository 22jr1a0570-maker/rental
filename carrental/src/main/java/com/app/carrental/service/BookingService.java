package com.app.carrental.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;

import com.app.carrental.entity.*;
import com.app.carrental.repository.*;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final CarRepository carRepository;

    // 🔥 BOOK CAR
    public BookingEntity bookCar(BookingEntity booking) {

        CarEntity car = carRepository.findById(
                booking.getCar().getId()
        ).orElseThrow(() -> new RuntimeException("Car not found"));

        // ✅ Check if car is available
        if (!car.getAvailable()) {
            throw new RuntimeException("Car is not available");
        }

        long days = ChronoUnit.DAYS.between(
                booking.getStartDate(),
                booking.getEndDate()
        );

        if (days <= 0) {
            throw new RuntimeException("Invalid booking dates");
        }

        double total = days * car.getPricePerDay();

        booking.setTotalPrice(total);
        booking.setStatus("BOOKED");

        // ✅ Make car unavailable
        car.setAvailable(false);
        carRepository.save(car);

        return bookingRepository.save(booking);
    }

    // 🔥 GET USER BOOKINGS
    public List<BookingEntity> getUserBookings(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    // 🔥 RETURN CAR
    public BookingEntity returnCar(Long bookingId) {

        BookingEntity booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if ("RETURNED".equals(booking.getStatus())) {
            throw new RuntimeException("Car already returned");
        }

        booking.setStatus("RETURNED");

        // ✅ Make car available again
        CarEntity car = booking.getCar();
        car.setAvailable(true);
        carRepository.save(car);

        return bookingRepository.save(booking);
    }
}