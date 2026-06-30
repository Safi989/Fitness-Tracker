package io.reflectoring.demo.repository;

import io.reflectoring.demo.entity.ExerciseLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExerciseLogRepository extends JpaRepository<ExerciseLog, Long> {
    List<ExerciseLog> findByWorkoutId(Long workoutId);
}