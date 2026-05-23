package com.example.travel_seats.service;

import com.example.travel_seats.entity.Event;
import com.example.travel_seats.entity.User;

import java.util.List;

public interface EventService
{
    Event createEvent(String title, User creator);

    Event findByPublicToken(String token);

    List<Event> findAllEventsPerCreator(User creator);

    Event findEventById(Long id);

    Event findByPublicId(String publicId);
}
