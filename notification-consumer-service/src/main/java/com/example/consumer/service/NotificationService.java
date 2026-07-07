package com.example.consumer.service;

import com.example.consumer.event.UserCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class NotificationService {

    public void sendWelcomeEmail(UserCreatedEvent event) {
        log.info("""
                
                ================================
                Notification Sent Successfully
                User Id : {}
                Name    : {}
                Email   : {}
                ================================""",
                event.getUserId(),
                event.getName(),
                event.getEmail());
    }
}
