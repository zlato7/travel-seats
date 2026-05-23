package com.example.travel_seats.service.impl;

import com.example.travel_seats.service.EmailService;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService
{
    private JavaMailSender emailSender;

    public EmailServiceImpl(JavaMailSender emailSender)
    {
        this.emailSender = emailSender;
    }

    @Override
    public void sendEventCreatedEmail(String email, String eventLink)
    {
        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(email);
        message.setSubject("Event created successfully");
        message.setText("Your event was created successfully.\n\n" +
                "You can open it here:\n" +
                eventLink);

        emailSender.send(message);
    }
}
