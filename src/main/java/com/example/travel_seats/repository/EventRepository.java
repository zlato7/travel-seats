package com.example.travel_seats.repository;

import com.example.travel_seats.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Event, Long>
{
    Optional<Event> findByPublicToken(String publicToken);

    List<Event> findByCreatorId(Long creatorId);

    Event findByPublicId(String publicId);
}
