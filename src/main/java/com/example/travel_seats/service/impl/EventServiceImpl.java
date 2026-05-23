package com.example.travel_seats.service.impl;

import com.example.travel_seats.entity.Event;
import com.example.travel_seats.entity.User;
import com.example.travel_seats.repository.EventRepository;
import com.example.travel_seats.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EventServiceImpl implements EventService
{
    private EventRepository eventRepository;

    @Autowired
    public EventServiceImpl(EventRepository eventRepository)
    {
        this.eventRepository = eventRepository;
    }

    @Override
    public Event createEvent(String title, User creator)
    {
        Event event = new Event();
        event.setTitle(title);
        event.setCreator(creator);
        event.setPublicToken(UUID.randomUUID().toString());
        event.setPublicId(UUID.randomUUID().toString());

        Event savedEvent = eventRepository.save(event);

        return savedEvent;
    }

    @Override
    public Event findByPublicToken(String token)
    {
        Event event = eventRepository.findByPublicToken(token)
                .orElseThrow(() -> new RuntimeException("Event not found"));
        return event;
    }

    @Override
    public List<Event> findAllEventsPerCreator(User creator)
    {
        return eventRepository.findByCreatorId(creator.getId());
    }

    @Override
    public Event findEventById(Long id)
    {
        return  eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
    }

    @Override
    public Event findByPublicId(String publicId)
    {
       return eventRepository.findByPublicId(publicId);
    }
}
