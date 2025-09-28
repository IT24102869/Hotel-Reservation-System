//// PayHallsController.java (new)
//package com.example.demo.controllers;
//
//import com.example.demo.model.Booking;
//import com.example.demo.model.PayHalls;
//import com.example.demo.services.BookingService;
//import com.example.demo.services.PayHallsService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/payments")
//public class PayHallsController {
//    @Autowired
//    private PayHallsService payHallsService;
//
//    @Autowired
//    private BookingService bookingService; // To update booking after payment
//
//    @PostMapping
//    public PayHalls createPayment(@RequestBody PayHalls payHalls) {
//        PayHalls saved = payHallsService.createPayment(payHalls);
//        // Update booking to 'paid'
//        Booking booking = bookingService.getBookingById(payHalls.getBookingId());
//        booking.setStatus("paid");
//        bookingService.updateBooking(booking);
//        return saved;
//    }
//}