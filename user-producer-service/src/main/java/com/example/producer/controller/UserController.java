package com.example.producer.controller;

import com.example.producer.dto.UserRequest;
import com.example.producer.dto.UserResponse;
import com.example.producer.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(@Valid @RequestBody UserRequest request) {
        log.info("Received user registration request for email={}", request.getEmail().replaceAll("[\r\n]", "_"));
        return userService.registerUser(request);
    }
}
