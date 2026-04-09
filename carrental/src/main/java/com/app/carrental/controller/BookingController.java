package com.app.carrental.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.app.carrental.entity.BookingEntity;
import com.app.carrental.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
@CrossOrigin("*")
public class BookingController {

    private final BookingService bookingService;

    // ✅ Book Car
    @PostMapping
    public BookingEntity bookCar(@RequestBody BookingEntity booking) {
        return bookingService.bookCar(booking);
    }

    // ✅ Get User Bookings
    @GetMapping("/user/{id}")
    public List<BookingEntity> getUserBookings(@PathVariable Long id) {
        return bookingService.getUserBookings(id);
    }

    // 🔥 NEW: Return Car
    @PutMapping("/return/{id}")
    public BookingEntity returnCar(@PathVariable Long id) {
        return bookingService.returnCar(id);
    }
}