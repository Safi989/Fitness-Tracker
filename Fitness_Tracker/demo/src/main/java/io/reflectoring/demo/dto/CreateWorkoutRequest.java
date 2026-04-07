package io.reflectoring.demo.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public class CreateWorkoutRequest {
    @NotBlank(message = "name is required")
    private String name;

    private LocalDate date; // optional

    public CreateWorkoutRequest() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}