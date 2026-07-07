package com.example.producer.service;

import com.example.producer.dto.UserRequest;
import com.example.producer.dto.UserResponse;
import com.example.producer.entity.User;
import com.example.producer.event.UserCreatedEvent;
import com.example.producer.producer.UserEventProducer;
import com.example.producer.repository.UserRepository;
import com.example.producer.util.UserMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final UserEventProducer userEventProducer;

    public UserService(UserRepository userRepository, UserEventProducer userEventProducer) {
        this.userRepository = userRepository;
        this.userEventProducer = userEventProducer;
    }

    @Transactional
    public UserResponse registerUser(UserRequest request) {
        log.info("Registering user with email={}", request.getEmail());

        User user = UserMapper.toEntity(request);
        User savedUser = userRepository.save(user);
        log.info("User saved successfully with id={}", savedUser.getId());

        UserCreatedEvent event = UserMapper.toEvent(savedUser);
        userEventProducer.publishUserCreatedEvent(event);

        return UserMapper.toResponse(savedUser);
    }
}
