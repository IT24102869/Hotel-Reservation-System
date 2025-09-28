package com.example.demo.repositories;

import com.example.demo.model.HallsPayment;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface HallsPaymentRepository extends CrudRepository<HallsPayment, Long> {
    List<HallsPayment> findByRoomHallId(Long roomHallId);
}