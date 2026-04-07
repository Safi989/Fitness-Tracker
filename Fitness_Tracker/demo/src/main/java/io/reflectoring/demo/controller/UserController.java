package io.reflectoring.demo.controller;

import io.reflectoring.demo.User;
import io.reflectoring.demo.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import io.reflectoring.demo.dto.CreateUserRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping
    public User createUser(@Valid @RequestBody CreateUserRequest req) {
        User user = new User();
        user.setEmail(req.getEmail().trim());
        return userRepository.save(user);
    }}