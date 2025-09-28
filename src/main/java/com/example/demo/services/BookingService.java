package com.example.demo.services;

import com.example.demo.model.HallsPayment;
import com.example.demo.model.RoomsHalls;
import com.example.demo.repositories.HallsPaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BookingService {

    @Autowired
    private HallsPaymentRepository hallsPaymentRepository;

    @Autowired
    private RoomsHallsService roomsHallsService;

    public HallsPayment bookAndPay(HallsPayment payment) {
        RoomsHalls rh = roomsHallsService.getRoomOrHallById(payment.getRoomHallId());

        if (!rh.isAvailable()) {
            throw new IllegalArgumentException("This room or hall is not available for booking.");
        }

        if (payment.getStartDate() == null || payment.getEndDate() == null || payment.getStartDate().isAfter(payment.getEndDate())) {
            throw new IllegalArgumentException("Invalid date range. Start date must be before or equal to end date.");
        }

        // Check for overlapping bookings
        List<HallsPayment> existingBookings = hallsPaymentRepository.findByRoomHallId(payment.getRoomHallId());
        boolean overlaps = existingBookings.stream().anyMatch(existing ->
                !payment.getEndDate().isBefore(existing.getStartDate()) &&
                        !payment.getStartDate().isAfter(existing.getEndDate())
        );
        if (overlaps) {
            throw new IllegalArgumentException("Date range overlaps with an existing booking.");
        }

        // Calculate total price (inclusive days)
        long days = ChronoUnit.DAYS.between(payment.getStartDate(), payment.getEndDate()) + 1;
        payment.setTotalPrice((int) days * rh.getPrice());

        // Simulate payment success and save
        return hallsPaymentRepository.save(payment);
    }
}