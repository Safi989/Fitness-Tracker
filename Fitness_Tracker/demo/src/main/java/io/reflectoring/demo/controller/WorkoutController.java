package io.reflectoring.demo.controller;

import io.reflectoring.demo.entity.ExerciseLog;
import io.reflectoring.demo.entity.User;
import io.reflectoring.demo.entity.WorkoutLog;
import io.reflectoring.demo.dto.CreateExerciseRequest;
import io.reflectoring.demo.dto.CreateWorkoutRequest;
import io.reflectoring.demo.dto.DtoMapper;
import io.reflectoring.demo.dto.ExerciseLogResponse;
import io.reflectoring.demo.dto.WorkoutLogResponse;
import io.reflectoring.demo.repository.ExerciseLogRepository;
import io.reflectoring.demo.repository.UserRepository;
import io.reflectoring.demo.repository.WorkoutLogRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.Valid;

@RestController
public class WorkoutController {

    private final UserRepository userRepository;
    private final WorkoutLogRepository workoutLogRepository;
    private final ExerciseLogRepository exerciseLogRepository;

    public WorkoutController(UserRepository userRepository,
                             WorkoutLogRepository workoutLogRepository,
                             ExerciseLogRepository exerciseLogRepository) {
        this.userRepository = userRepository;
        this.workoutLogRepository = workoutLogRepository;
        this.exerciseLogRepository = exerciseLogRepository;
    }

    @PostMapping("/users/{userId}/workouts")
    @ResponseStatus(HttpStatus.CREATED)
    public WorkoutLogResponse createWorkout(@PathVariable Long userId,
                                            @Valid @RequestBody CreateWorkoutRequest req) {

        if (req.getName() == null || req.getName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "name is required");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found"));

        LocalDate date = (req.getDate() == null) ? LocalDate.now() : req.getDate();
        WorkoutLog saved = workoutLogRepository.save(new WorkoutLog(user, date, req.getName()));

        return DtoMapper.toWorkoutLogResponse(saved);
    }

    @PostMapping("/workouts/{workoutId}/exercises")
    @ResponseStatus(HttpStatus.CREATED)
    public ExerciseLogResponse addExercise(@PathVariable Long workoutId,
                                           @Valid @RequestBody CreateExerciseRequest req) {

        WorkoutLog workout = workoutLogRepository.findById(workoutId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "workout not found"));

        ExerciseLog ex = new ExerciseLog(
                req.getExerciseName(),
                req.getSets(),
                req.getReps(),
                req.getWeight()
        );
        ex.setWorkout(workout);

        ExerciseLog saved = exerciseLogRepository.save(ex);
        return DtoMapper.toExerciseLogResponse(saved);
    }

    @GetMapping("/users/{userId}/workouts")
    public List<WorkoutLogResponse> getWorkoutHistory(@PathVariable Long userId) {

        if (!userRepository.existsById(userId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found");
        }

        return workoutLogRepository.findByUser_Id(userId)
                .stream()
                .map(DtoMapper::toWorkoutLogResponse)
                .toList();
    }

    @GetMapping("/workouts/{workoutId}/exercises")
    public List<ExerciseLogResponse> getExercises(@PathVariable Long workoutId) {

        if (!workoutLogRepository.existsById(workoutId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "workout not found");
        }

        return exerciseLogRepository.findByWorkoutId(workoutId)
                .stream()
                .map(DtoMapper::toExerciseLogResponse)
                .toList();
    }
}