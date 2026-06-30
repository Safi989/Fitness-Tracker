package io.reflectoring.demo.controller;

import io.reflectoring.demo.entity.CalorieLog;
import io.reflectoring.demo.entity.User;
import io.reflectoring.demo.dto.CalorieLogResponse;
import io.reflectoring.demo.dto.CreateCalorieLogRequest;
import io.reflectoring.demo.dto.DtoMapper;
import io.reflectoring.demo.repository.CalorieLogRepository;
import io.reflectoring.demo.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.Valid;

@RestController
public class CalorieController {

    private final UserRepository userRepository;
    private final CalorieLogRepository calorieLogRepository;

    public CalorieController(UserRepository userRepository, CalorieLogRepository calorieLogRepository) {
        this.userRepository = userRepository;
        this.calorieLogRepository = calorieLogRepository;
    }

    @PostMapping("/users/{id}/calories")
    @ResponseStatus(HttpStatus.CREATED)
    public CalorieLogResponse addCalories(@PathVariable Long id,
                                          @Valid @RequestBody CreateCalorieLogRequest req) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        LocalDate date = (req.date != null) ? req.date : LocalDate.now();

        CalorieLog log = new CalorieLog(user, date, req.calories, req.note);
        CalorieLog saved = calorieLogRepository.save(log);

        return DtoMapper.toCalorieLogResponse(saved);
    }

    @GetMapping("/users/{id}/calories")
    public List<CalorieLogResponse> getCalories(
            @PathVariable Long id,
            @RequestParam(required = false) LocalDate date
    ) {
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        if (date != null) {
            return calorieLogRepository.findByUserIdAndDateOrderByCreatedAtDesc(id, date)
                    .stream()
                    .map(DtoMapper::toCalorieLogResponse)
                    .toList();
        }

        return calorieLogRepository.findByUserIdOrderByDateDescCreatedAtDesc(id)
                .stream()
                .map(DtoMapper::toCalorieLogResponse)
                .toList();
    }
}