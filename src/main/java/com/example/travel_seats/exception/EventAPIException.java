package com.example.travel_seats.exception;

import org.springframework.http.HttpStatus;

public class EventAPIException extends RuntimeException
{
    private HttpStatus status;

    private String message;

    public EventAPIException(HttpStatus status, String message)
    {
        this.status = status;
        this.message = message;
    }

    public HttpStatus getStatus()
    {
        return status;
    }

    @Override
    public String getMessage()
    {
        return message;
    }
}
