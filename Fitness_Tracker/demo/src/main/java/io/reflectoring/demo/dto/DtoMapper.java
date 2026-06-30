package io.reflectoring.demo.dto;

import io.reflectoring.demo.entity.*;

public class DtoMapper {

    public static UserResponse toUserResponse(User u) {
        return new UserResponse(u.getId(), u.getEmail());
    }

    public static WeightLogResponse toWeightLogResponse(WeightLog w) {
        return new WeightLogResponse(w.getId(), w.getDate(), w.getWeight(), w.getUser().getId());
    }

    public static CalorieLogResponse toCalorieLogResponse(CalorieLog c) {
        return new CalorieLogResponse(
                c.getId(),
                c.getDate(),
                c.getCalories(),
                c.getNote(),
                c.getCreatedAt(),
                c.getUser().getId()
        );
    }

    public static WorkoutLogResponse toWorkoutLogResponse(WorkoutLog w) {
        return new WorkoutLogResponse(w.getId(), w.getDate(), w.getName(), w.getUser().getId());
    }

    public static ExerciseLogResponse toExerciseLogResponse(ExerciseLog e) {
        return new ExerciseLogResponse(
                e.getId(),
                e.getExerciseName(),
                e.getSets(),
                e.getReps(),
                e.getWeight(),
                e.getWorkout().getId()
        );
    }
}