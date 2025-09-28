package com.example.demo.services;

import com.example.demo.model.Calendarview;
import com.example.demo.repositories.CalendarviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CalendarviewService {

    @Autowired
    private CalendarviewRepository calendarviewRepository;

    public Calendarview addCalendarview(Calendarview calendarview) {
        // Validation
        if (calendarview.getDate() == null || calendarview.getDate().isEmpty()) {
            throw new IllegalArgumentException("Date is required");
        }
        if (calendarview.getWedingtype() == null || !calendarview.getWedingtype().matches("Hindu|Muslim|Christian")) {
            throw new IllegalArgumentException("Wedding type must be 'Hindu', 'Muslim', or 'Christian'");
        }
        if (calendarview.getDiscription() == null || calendarview.getDiscription().isEmpty()) {
            throw new IllegalArgumentException("Description is required");
        }
        if (calendarview.getLocation() == null || !calendarview.getLocation().matches("Jaffna|Vaniya|Mannar|Kilinochi|Mullaithevu")) {
            throw new IllegalArgumentException("Location must be 'Jaffna', 'Vaniya', 'Mannar', 'Kilinochi', or 'Mullaithevu'");
        }
        if (calendarview.getTime() == null || calendarview.getTime().isEmpty()) {
            throw new IllegalArgumentException("Time is required");
        }
        return calendarviewRepository.save(calendarview);
    }

    public List<Calendarview> getAllCalendarview() {
        return (List<Calendarview>) calendarviewRepository.findAll();
    }

    public List<Calendarview> filterCalendarview(String weddingType, String date, String month) {
        if (weddingType != null && !weddingType.isEmpty() && !"All".equalsIgnoreCase(weddingType)) {
            return (List<Calendarview>) calendarviewRepository.findByWedingtype(weddingType);
        }
        if (date != null && !date.isEmpty()) {
            return (List<Calendarview>) calendarviewRepository.findByDate(date);
        }
        if (month != null && !month.isEmpty() && !"All".equalsIgnoreCase(month)) {
            return (List<Calendarview>) calendarviewRepository.findByDateContaining(month);
        }
        return (List<Calendarview>) calendarviewRepository.findAll();
    }
}