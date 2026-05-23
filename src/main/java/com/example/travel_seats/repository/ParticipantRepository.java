package com.example.travel_seats.repository;

import com.example.travel_seats.entity.Event;
import com.example.travel_seats.entity.Participant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ParticipantRepository extends JpaRepository<Participant, Long>
{
    List<Participant> findByEvent(Event event);
}
