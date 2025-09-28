//// PayHallsService.java (new)
//package com.example.demo.services;
//
//import com.example.demo.model.PayHalls;
//import com.example.demo.repositories.PayHallsRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//@Service
//public class PayHallsService {
//    @Autowired
//    private PayHallsRepository payHallsRepository;
//
//    public PayHalls createPayment(PayHalls payHalls) {
//        // Simulate payment validation (in real app, integrate gateway)
//        if (payHalls.getCardNumber().length() != 16 || payHalls.getCvv().length() != 3) {
//            throw new IllegalArgumentException("Invalid card details");
//        }
//        return payHallsRepository.save(payHalls);
//    }
//}