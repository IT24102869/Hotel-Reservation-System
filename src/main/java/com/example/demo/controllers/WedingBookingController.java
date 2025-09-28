package com.example.demo.controllers;

import com.example.demo.model.WedingBooking;
import com.example.demo.services.WedingBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/booking")
public class WedingBookingController {

    @Autowired
    private WedingBookingService wedingBookingService;

    @GetMapping("/book")
    public String showBookingPage() {
        return "booking"; // Maps to booking.html
    }

    @PostMapping
    @ResponseBody
    public ResponseEntity<?> addWedingBooking(@RequestBody WedingBooking wedingBooking) {
        try {
            WedingBooking savedBooking = wedingBookingService.addWedingBooking(wedingBooking);
            return ResponseEntity.ok(savedBooking);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Error response class
    static class ErrorResponse {
        private String message;

        public ErrorResponse(String message) {
            this.message = message;
        }

        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
}