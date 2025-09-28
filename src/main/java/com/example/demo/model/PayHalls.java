// PayHalls.java (new model for payments, but note: do not store real card details in production!)
package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "payhalls")
public class PayHalls {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long bookingId;

    @Column(nullable = false)
    private String cardNumber; // For demo only; mask or don't store in real app

    @Column(nullable = false)
    private String expiry;

    @Column(nullable = false)
    private String cvv; // For demo only

    // Getters, Setters, Constructors...
    public PayHalls() {}

    public PayHalls(Long bookingId, String cardNumber, String expiry, String cvv) {
        this.bookingId = bookingId;
        this.cardNumber = cardNumber;
        this.expiry = expiry;
        this.cvv = cvv;
    }

    // ... add getters and setters
}