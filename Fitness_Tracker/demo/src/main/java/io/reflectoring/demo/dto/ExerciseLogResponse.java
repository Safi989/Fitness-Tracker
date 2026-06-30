package io.reflectoring.demo.dto;

public record ExerciseLogResponse(
        Long id,
        String exerciseName,
        Integer sets,
        Integer reps,
        Double weight,
        Long workoutId
) {}