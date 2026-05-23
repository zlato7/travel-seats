package com.example.travel_seats.repository;

import com.example.travel_seats.entity.Car;
import com.example.travel_seats.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarRepository extends JpaRepository<Car, Long>
{
    List<Car> findByEvent(Event event);
}
