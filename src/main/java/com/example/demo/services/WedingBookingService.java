package com.example.demo.services;

import com.example.demo.model.WedingBooking;
import com.example.demo.repositories.WedingBookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Service
public class WedingBookingService {

    @Autowired
    private WedingBookingRepository wedingBookingRepository;

    public WedingBooking addWedingBooking(WedingBooking wedingBooking) {
        // Generate unique ID
        wedingBooking.setId(UUID.randomUUID().toString());
        // Set current date as booking date
        wedingBooking.setDate(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));

        // Basic validation
        if (wedingBooking.getEmail() == null || wedingBooking.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (wedingBooking.getPrice() == null || !wedingBooking.getPrice().matches("\\$\\d+")) {
            throw new IllegalArgumentException("Price must be in format '$ followed by digits'");
        }
        if (wedingBooking.getPackageType() == null || wedingBooking.getPackageType().isEmpty()) {
            throw new IllegalArgumentException("Package type is required");
        }
        // Payment validation
        if (wedingBooking.getCardNumber() == null || !wedingBooking.getCardNumber().matches("\\d{16}")) {
            throw new IllegalArgumentException("Card number must be 16 digits without spaces");
        }
        if (wedingBooking.getCardType() == null || wedingBooking.getCardType().isEmpty()) {
            throw new IllegalArgumentException("Card type is required");
        }
        if (wedingBooking.getCardholderName() == null || !wedingBooking.getCardholderName().matches("[a-zA-Z\\s]+")) {
            throw new IllegalArgumentException("Cardholder name must contain only letters and spaces");
        }
        if (wedingBooking.getExpiryDate() == null || !wedingBooking.getExpiryDate().matches("\\d{2}/\\d{2}")) {
            throw new IllegalArgumentException("Expiry date must be in MM/YY format");
        }
        if (wedingBooking.getCvv() == null || !wedingBooking.getCvv().matches("\\d{3}")) {
            throw new IllegalArgumentException("CVV must be 3 digits");
        }

        return wedingBookingRepository.save(wedingBooking);
    }
}