package com.example.travel_seats.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "cars")
public class Car
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer totalSeats;

    @Column(nullable = false)
    private Integer availableSeats;

    @OneToOne(optional = false)
    @JoinColumn(name = "driver_id", unique = true)
    private Participant driver;

    @ManyToOne(optional = false)
    @JoinColumn(name = "event_id")
    private Event event;

    public Long getId()
    {
        return id;
    }

    public Integer getTotalSeats()
    {
        return totalSeats;
    }

    public void setTotalSeats(Integer totalSeats)
    {
        this.totalSeats = totalSeats;
    }

    public Integer getAvailableSeats()
    {
        return availableSeats;
    }

    public void setAvailableSeats(Integer availableSeats)
    {
        this.availableSeats = availableSeats;
    }

    public Participant getDriver()
    {
        return driver;
    }

    public void setDriver(Participant driver)
    {
        this.driver = driver;
    }

    public Event getEvent()
    {
        return event;
    }

    public void setEvent(Event event)
    {
        this.event = event;
    }
}
