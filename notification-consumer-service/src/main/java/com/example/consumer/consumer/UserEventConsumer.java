package com.example.consumer.consumer;

import com.example.consumer.event.UserCreatedEvent;
import com.example.consumer.service.NotificationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class UserEventConsumer {

    private final NotificationService notificationService;

    public UserEventConsumer(NotificationService notificationService) {
        this.notificationService = notificationService;
        log.info("Consumer Started - UserEventConsumer initialized and listening on topic: user-created");
    }

    @KafkaListener(
            topics = "${kafka.topic.user-created}",
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(UserCreatedEvent event) {
        log.info("Event Received - userId: {}, email: {}", event.getUserId(), event.getEmail());
        notificationService.sendWelcomeEmail(event);
        log.info("Notification Sent - userId: {}", event.getUserId());
    }
}
