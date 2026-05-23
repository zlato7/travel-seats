package com.example.travel_seats.dto;

import jakarta.validation.constraints.NotBlank;

public class EventDto
{
    @NotBlank(message = "Title is required")
    private String title;

    public EventDto()
    {
    }

    public EventDto(String title)
    {
        this.title = title;
    }

    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }
}
