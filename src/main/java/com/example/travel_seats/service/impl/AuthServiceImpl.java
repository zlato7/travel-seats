package com.example.travel_seats.service.impl;

import com.example.travel_seats.dto.LoginUserDto;
import com.example.travel_seats.dto.RegisterUserDto;
import com.example.travel_seats.entity.User;
import com.example.travel_seats.exception.EventAPIException;
import com.example.travel_seats.mapper.UserMapper;
import com.example.travel_seats.repository.UserRepository;
import com.example.travel_seats.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService
{
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder)
    {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String register(RegisterUserDto registerUserDto)
    {
        if (userRepository.existsByUserName(registerUserDto.getUserName()))
        {
            throw new EventAPIException(HttpStatus.BAD_REQUEST, "Username already exists");
        }
        if (userRepository.existsByEmail(registerUserDto.getEmail()))
        {
            throw new EventAPIException(HttpStatus.BAD_REQUEST, "Email already exists");
        }

        User user = UserMapper.mapToUser(registerUserDto);
        user.setPassword(passwordEncoder.encode(registerUserDto.getPassword()));
        userRepository.save(user);

        return "User Registered Successfully!";
    }

    @Override
    public String login(LoginUserDto loginDto)
    {
        return "";
    }
}
