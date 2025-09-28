// Booking.java (new model)
package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long roomHallId;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Column(nullable = false)
    private String status; // pending, paid, approved, rejected

    // Getters, Setters, Constructors...
    public Booking() {}

    public Booking(Long roomHallId, LocalDate startDate, LocalDate endDate, String status) {
        this.roomHallId = roomHallId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    // ... add getters and setters
}