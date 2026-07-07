package com.example.producer.util;

import com.example.producer.dto.UserRequest;
import com.example.producer.dto.UserResponse;
import com.example.producer.entity.User;
import com.example.producer.event.UserCreatedEvent;

import java.time.LocalDateTime;

public final class UserMapper {

    private UserMapper() {
    }

    public static User toEntity(UserRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        return user;
    }

    public static UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail());
    }

    public static UserCreatedEvent toEvent(User user) {
        return new UserCreatedEvent(user.getId(), user.getName(), user.getEmail(), LocalDateTime.now());
    }
}
