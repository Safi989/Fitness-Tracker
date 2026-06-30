package io.reflectoring.demo.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record CalorieLogResponse(
        Long id,
        LocalDate date,
        Integer calories,
        String note,
        LocalDateTime createdAt,
        Long userId
) {}