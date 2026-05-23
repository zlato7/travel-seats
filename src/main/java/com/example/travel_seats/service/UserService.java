package com.example.travel_seats.service;

import com.example.travel_seats.entity.User;

public interface UserService
{
    User findByEmail(String email);
}
