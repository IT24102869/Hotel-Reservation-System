package com.example.demo.controllers;

import com.example.demo.model.Calendarview;
import com.example.demo.services.CalendarviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/calendarview")
public class CalendarviewController {

    @Autowired
    private CalendarviewService calendarviewService;

    @GetMapping("/add")
    public String showAddCalendarviewPage() {
        return "AddCalendarview"; // Maps to AddCalendarview.html
    }

    @GetMapping("/view")
    public String showCalendarviewPage() {
        return "calendarview"; // Maps to calendarview.html
    }

    @GetMapping
    @ResponseBody
    public List<Calendarview> getAllCalendarview() {
        return (List<Calendarview>) calendarviewService.getAllCalendarview();
    }

    @GetMapping("/filter")
    @ResponseBody
    public List<Calendarview> filterCalendarview(
            @RequestParam(required = false) String weddingType,
            @RequestParam(required = false) String date,
            @RequestParam(required = false) String month) {
        return calendarviewService.filterCalendarview(weddingType, date, month);
    }

    @PostMapping
    @ResponseBody
    public ResponseEntity<?> addCalendarview(@RequestBody Calendarview calendarview) {
        try {
            Calendarview savedCalendarview = calendarviewService.addCalendarview(calendarview);
            return ResponseEntity.ok(savedCalendarview);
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