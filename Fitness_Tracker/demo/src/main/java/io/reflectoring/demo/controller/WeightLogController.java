package io.reflectoring.demo.controller;

import io.reflectoring.demo.entity.User;
import io.reflectoring.demo.repository.UserRepository;
import io.reflectoring.demo.entity.WeightLog;
import io.reflectoring.demo.repository.WeightLogRepository;
import io.reflectoring.demo.dto.WeightLogRequest;
import io.reflectoring.demo.dto.WeightLogResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/users/{userId}/weight")
public class WeightLogController {

    private final UserRepository userRepository;
    private final WeightLogRepository weightLogRepository;

    public WeightLogController(UserRepository userRepository, WeightLogRepository weightLogRepository) {
        this.userRepository = userRepository;
        this.weightLogRepository = weightLogRepository;
    }

    // POST /users/{id}/weight
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WeightLogResponse logWeight(@PathVariable Long userId,
                                       @Valid @RequestBody WeightLogRequest req) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found"));

        // assumes your WeightLog has constructor: WeightLog(User user, LocalDate date, double weight)
        WeightLog saved = weightLogRepository.save(
                new WeightLog(user, LocalDate.now(), req.getWeight())
        );

        return new WeightLogResponse(saved.getId(), saved.getDate(), saved.getWeight(), saved.getUser().getId());
    }

    // GET /users/{id}/weight
    @GetMapping
    public List<WeightLogResponse> getWeightHistory(@PathVariable Long userId) {
        // optional: return 404 if user doesn't exist
        if (!userRepository.existsById(userId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found");
        }

        return weightLogRepository.findByUser_Id(userId)
                .stream()
                .map(w -> new WeightLogResponse(w.getId(), w.getDate(), w.getWeight(), w.getUser().getId()))
                .toList();
    }
}