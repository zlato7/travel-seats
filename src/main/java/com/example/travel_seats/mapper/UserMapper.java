package com.example.travel_seats.mapper;

import com.example.travel_seats.dto.RegisterUserDto;
import com.example.travel_seats.entity.User;
import org.springframework.security.crypto.password.PasswordEncoder;

public class UserMapper
{
    public static RegisterUserDto mapToRegisterUserDto(User user)
    {
        RegisterUserDto userToReturn = new RegisterUserDto();
        userToReturn.setUserName(user.getUserName());
        userToReturn.setEmail(user.getEmail());
        return userToReturn;
    }

    public static User mapToUser(RegisterUserDto registerUserDto)
    {
        User user = new User();
        user.setUserName(registerUserDto.getUserName());
        user.setEmail(registerUserDto.getEmail());
        return user;
    }
}

