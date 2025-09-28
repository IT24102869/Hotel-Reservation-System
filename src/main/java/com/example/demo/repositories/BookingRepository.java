// BookingRepository.java (new)
package com.example.demo.repositories;

import com.example.demo.model.Booking;
import org.springframework.data.repository.CrudRepository;

public interface BookingRepository extends CrudRepository<Booking, Long> {
    // Add custom queries if needed, e.g., findByStatus("pending") for admin
}