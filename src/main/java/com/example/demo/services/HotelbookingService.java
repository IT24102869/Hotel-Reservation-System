package com.example.demo.services;

import com.example.demo.model.Hotelbooking;
import com.example.demo.model.RoomsHalls;
import com.example.demo.repositories.HotelbookingRepository;
import com.example.demo.repositories.RoomsHallsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Service
public class HotelbookingService {

    @Autowired
    private HotelbookingRepository hotelbookingRepository;

    @Autowired
    private RoomsHallsRepository roomsHallsRepository;

    @Transactional
    public Hotelbooking addHotelBooking(Hotelbooking hotelbooking) {
        // Generate unique ID
        hotelbooking.setId(UUID.randomUUID().toString());
        // Set current date as booking date
        hotelbooking.setDate(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));

        if (hotelbooking.getEmail() == null || hotelbooking.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (hotelbooking.getPrice() == null || !hotelbooking.getPrice().matches("\\$\\d+")) {
            throw new IllegalArgumentException("Price must be in format '$ followed by digits'");
        }
        if (hotelbooking.getStartDate() == null || hotelbooking.getEndDate() == null) {
            throw new IllegalArgumentException("Start date and end date are required");
        }

        // Handle room/hall booking
        if (hotelbooking.getRoomOrHall() != null && !hotelbooking.getRoomOrHall().isEmpty()) {
            try {
                Long roomHallId = Long.valueOf(hotelbooking.getRoomOrHall());
                RoomsHalls roomHall = roomsHallsRepository.findById(roomHallId)
                        .orElseThrow(() -> new IllegalArgumentException("Room/Hall not found with ID: " + roomHallId));
                if (roomHall.isAvailable()) { // Use isAvailable() for boolean field
                    roomHall.setAvailable(false);
                    roomsHallsRepository.save(roomHall);
                } else {
                    throw new IllegalStateException("Room/Hall with ID " + roomHallId + " is already booked");
                }
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid Room/Hall ID format: " + hotelbooking.getRoomOrHall());
            }
        }
        return hotelbookingRepository.save(hotelbooking);
    }

    public List<Hotelbooking> getAllHotelbookings() {
        return (List<Hotelbooking>) hotelbookingRepository.findAll();
    }
}