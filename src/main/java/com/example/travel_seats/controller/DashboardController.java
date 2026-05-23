package com.example.travel_seats.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user-dashboard")
public class DashboardController
{

    @GetMapping
    public String dashboard() {
        return "user-dashboard";
    }
}
