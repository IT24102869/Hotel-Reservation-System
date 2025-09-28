package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "wedingbooking")
public class WedingBooking {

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
    private String packageType;

    @Column
    private String image;

    @Column(nullable = false)
    private String cardNumber;

    @Column(nullable = false)
    private String cardType;

    @Column(nullable = false)
    private String cardholderName;

    @Column(nullable = false)
    private String expiryDate;

    @Column(nullable = false)
    private String cvv;

    // Default constructor
    public WedingBooking() {}

    // Parameterized constructor
    public WedingBooking(String id, String email, String date, String price, String packageType, String image, String cardNumber, String cardType, String cardholderName, String expiryDate, String cvv) {
        this.id = id;
        this.email = email;
        this.date = date;
        this.price = price;
        this.packageType = packageType;
        this.image = image;
        this.cardNumber = cardNumber;
        this.cardType = cardType;
        this.cardholderName = cardholderName;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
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

    public String getPackageType() { return packageType; }
    public void setPackageType(String packageType) { this.packageType = packageType; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public String getCardNumber() { return cardNumber; }
    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }

    public String getCardType() { return cardType; }
    public void setCardType(String cardType) { this.cardType = cardType; }

    public String getCardholderName() { return cardholderName; }
    public void setCardholderName(String cardholderName) { this.cardholderName = cardholderName; }

    public String getExpiryDate() { return expiryDate; }
    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }

    public String getCvv() { return cvv; }
    public void setCvv(String cvv) { this.cvv = cvv; }

    @Override
    public String toString() {
        return "WedingBooking{" +
                "id='" + id + '\'' +
                ", email='" + email + '\'' +
                ", date='" + date + '\'' +
                ", price='" + price + '\'' +
                ", packageType='" + packageType + '\'' +
                ", image='" + image + '\'' +
                ", cardNumber='" + cardNumber + '\'' +
                ", cardType='" + cardType + '\'' +
                ", cardholderName='" + cardholderName + '\'' +
                ", expiryDate='" + expiryDate + '\'' +
                ", cvv='" + cvv + '\'' +
                '}';
    }
}