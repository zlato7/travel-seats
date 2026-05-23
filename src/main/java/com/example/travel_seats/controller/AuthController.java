package com.example.travel_seats.controller;

import com.example.travel_seats.dto.LoginUserDto;
import com.example.travel_seats.dto.RegisterUserDto;
import com.example.travel_seats.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/auth")
public class AuthController
{
    private AuthService authService;

    public AuthController(AuthService authService)
    {
        this.authService = authService;
    }

    @GetMapping()
    public String home() {
        return "auth";
    }
    //TODO
    //login
    //logout
    //forgot password
    //reset password

    @GetMapping("/register")
    public String registerUser(Model model)
    {
        RegisterUserDto user = new RegisterUserDto();
        model.addAttribute("user", user);
        return "create-user";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("user") RegisterUserDto registerUserDto,
            BindingResult result,
            Model model)
    {
        if (result.hasErrors())
        {
            model.addAttribute("user", registerUserDto);
            return "create-user";
        }
        authService.register(registerUserDto);
        model.addAttribute("successMessage",
                "You Registered Successfully!");
        return "auth";
    }

    //    @PostMapping("/login")
    //    public ResponseEntity<JwtAuthResponseDto> login(@RequestBody LoginDto loginDto)
    //    {
    //       String token = authService.login(loginDto);
    //
    //       JwtAuthResponseDto jwtAuthResponseDto = new JwtAuthResponseDto();
    //       jwtAuthResponseDto.setAccessToken(token);
    //
    //       return new ResponseEntity<>(jwtAuthResponseDto, HttpStatus.OK);
    //    }

    //    public String registerUser(Model model)
    //    {
    //        RegisterUserDto user = new RegisterUserDto();
    //        model.addAttribute("user", user);
    //        return "create-user";
    //    }
    @GetMapping("/login")
    public String login(Model model)
    {
        LoginUserDto user = new LoginUserDto();
        model.addAttribute("user", user);
        return "login";
    }
}
