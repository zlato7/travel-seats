package com.example.travel_seats.service.impl;

import com.example.travel_seats.entity.User;
import com.example.travel_seats.repository.UserRepository;
import com.example.travel_seats.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService
{
    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository)
    {
        this.userRepository = userRepository;
    }

    @Override
    public User findByEmail(String email)
    {
        User user = userRepository.findByEmail(email)
                .orElseThrow(()->new RuntimeException("User not found"));

        return user;
    }
}
