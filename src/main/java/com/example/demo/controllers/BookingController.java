//// BookingController.java (new)
//package com.example.demo.controllers;
//
//import com.example.demo.model.Booking;
//import com.example.demo.services.BookingService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/bookings")
//public class BookingController {
//    @Autowired
//    private BookingService bookingService;
//
//    @PostMapping
//    public Booking createBooking(@RequestBody Booking booking) {
//        return bookingService.createBooking(booking);
//    }
//
//    @GetMapping("/{id}")
//    public Booking getBooking(@PathVariable Long id) {
//        return bookingService.getBookingById(id);
//    }
//
//    @PutMapping("/{id}")
//    public Booking updateBooking(@PathVariable Long id, @RequestBody Booking booking) {
//        booking.setId(id);
//        return bookingService.updateBooking(booking);
//    }
//
//    // Admin endpoint
//    @PostMapping("/{id}/approve")
//    public Booking approveBooking(@PathVariable Long id) {
//        return bookingService.approveBooking(id);
//    }
//}