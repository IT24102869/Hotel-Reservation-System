package com.example.demo.repositories;

import com.example.demo.model.WedingBooking;
import org.springframework.data.repository.CrudRepository;

public interface WedingBookingRepository extends CrudRepository<WedingBooking, String> {
}