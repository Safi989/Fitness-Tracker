package io.reflectoring.demo.controller;

import io.reflectoring.demo.entity.User;
import io.reflectoring.demo.repository.UserRepository;
import io.reflectoring.demo.dto.CreateUserRequest;
import io.reflectoring.demo.dto.UserResponse;
import io.reflectoring.demo.dto.DtoMapper;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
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
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(@Valid @RequestBody CreateUserRequest req) {

        String email = req.getEmail().trim();

        if (email.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email cannot be empty");
        }

        User user = new User();
        user.setEmail(email);

        User saved = userRepository.save(user);

        return DtoMapper.toUserResponse(saved);
    }
}