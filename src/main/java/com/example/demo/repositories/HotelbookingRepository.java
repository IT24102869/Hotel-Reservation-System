package com.example.demo.repositories;

import com.example.demo.model.Hotelbooking;
import org.springframework.data.repository.CrudRepository;

public interface HotelbookingRepository extends CrudRepository<Hotelbooking, String> {
}