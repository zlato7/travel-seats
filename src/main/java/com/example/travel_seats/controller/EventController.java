package com.example.travel_seats.controller;

import com.example.travel_seats.dto.EventDto;
import com.example.travel_seats.entity.Event;
import com.example.travel_seats.entity.User;
import com.example.travel_seats.service.EmailService;
import com.example.travel_seats.service.EventService;
import com.example.travel_seats.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/events")
public class EventController
{
    private EventService eventService;
    private UserService userService;
    private EmailService emailService;

    public EventController(EventService eventService, UserService userService, EmailService emailService)
    {
        this.eventService = eventService;
        this.userService = userService;
        this.emailService = emailService;
    }

    @GetMapping
    public String getEvents(Model model, Authentication authentication)
    {
        String email = authentication.getName();
        User creator = userService.findByEmail(email);

        List<Event> events = eventService.findAllEventsPerCreator(creator);
        model.addAttribute("events", events);
        return "events";
    }
    @GetMapping("/{id}")
    public String getEventById(@PathVariable Long id, Model model, Authentication authentication)
    {
        String email = authentication.getName();
        User creator = userService.findByEmail(email);

        Event event = eventService.findEventById(id);

        if (event.getCreator().getId() == creator.getId())
        {
            model.addAttribute("events", event);
            return "event-details";
        }
        throw new ResponseStatusException(HttpStatus.FORBIDDEN);
    }

    @GetMapping("/share/{publicId}")
    public String getEventByPublicId(@PathVariable String publicId, Model model)
    {
        Event event = eventService.findByPublicId(publicId);
        model.addAttribute("event", event);
        return "event-details";
    }

    @GetMapping("/new")
    public String newEvent(Model model)
    {
        EventDto event = new EventDto();
        model.addAttribute("event", event);

        return "create-event";
    }

    @PostMapping
    public String saveEvent(@Valid @ModelAttribute("event") EventDto eventDto,
            BindingResult result,
            Authentication authentication,
            Model model)
    {
        if (result.hasErrors())
        {
            model.addAttribute("event", eventDto);
            return "create-event";
        }
        String email = authentication.getName();
        User creator = userService.findByEmail(email);

        Event savedEvent = eventService.createEvent(eventDto.getTitle(), creator);

        String eventLink = "http://localhost:8080/events/share/" + savedEvent.getPublicId();

        emailService.sendEventCreatedEmail(creator.getEmail(), eventLink);

        return "redirect:/events/share/" + savedEvent.getPublicId();
    }
}
