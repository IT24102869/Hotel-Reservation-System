package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "hotelbooking")
public class Hotelbooking {

    @Id
    @Column(nullable = false)
    private String id;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String date;

    @Column(nullable = false)
    private String price;

    @Column(nullable = false)
    private String startDate;

    @Column(nullable = false)
    private String endDate;

    @Column(nullable = false)
    private String roomOrHall;

    // Default constructor
    public Hotelbooking() {}

    // Parameterized constructor
    public Hotelbooking(String id, String email, String date, String price, String startDate, String endDate, String roomOrHall) {
        this.id = id;
        this.email = email;
        this.date = date;
        this.price = price;
        this.startDate = startDate;
        this.endDate = endDate;
        this.roomOrHall = roomOrHall;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getPrice() { return price; }
    public void setPrice(String price) { this.price = price; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public String getRoomOrHall() { return roomOrHall; }
    public void setRoomOrHall(String roomOrHall) { this.roomOrHall = roomOrHall; }

    @Override
    public String toString() {
        return "Hotelbooking{" +
                "id='" + id + '\'' +
                ", email='" + email + '\'' +
                ", date='" + date + '\'' +
                ", price='" + price + '\'' +
                ", startDate='" + startDate + '\'' +
                ", endDate='" + endDate + '\'' +
                ", roomOrHall='" + roomOrHall + '\'' +
                '}';
    }
}