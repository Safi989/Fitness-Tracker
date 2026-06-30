package io.reflectoring.demo.dto;

import java.time.LocalDate;

public record WorkoutLogResponse(
        Long id,
        LocalDate date,
        String name,
        Long userId
    ) {}
