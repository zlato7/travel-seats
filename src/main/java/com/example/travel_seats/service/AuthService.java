package com.example.travel_seats.service;

import com.example.travel_seats.dto.LoginUserDto;
import com.example.travel_seats.dto.RegisterUserDto;

public interface AuthService
{
    String register(RegisterUserDto registerUserDto);

    String login(LoginUserDto loginDto);

}
