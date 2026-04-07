package io.reflectoring.demo.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.time.LocalDate;

public class CreateCalorieLogRequest {
    public LocalDate date;     // optional; if null we use today

    @NotNull(message = "calories is required")
    @PositiveOrZero(message = "calories must be >= 0")
    public Integer calories;   // required

    public String note;        // optional
}