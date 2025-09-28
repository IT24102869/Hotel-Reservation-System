package com.example.demo.controllers;

import com.example.demo.model.Hotelbooking;
import com.example.demo.services.HotelbookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/hotelbooking")
public class HotelbookingController {

    @Autowired
    private HotelbookingService hotelbookingService;

    @GetMapping
    @ResponseBody
    public List<Hotelbooking> getAllHotelbookings() {
        return (List<Hotelbooking>) hotelbookingService.getAllHotelbookings();
    }

    @PostMapping
    @ResponseBody
    public ResponseEntity<?> addHotelbooking(@RequestBody Hotelbooking hotelbooking) {
        try {
            Hotelbooking savedBooking = hotelbookingService.addHotelBooking(hotelbooking);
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