package io.reflectoring.demo.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class WeightLogRequest {
    @NotNull(message = "weight is required")
    @PositiveOrZero(message = "weight must be >= 0")
    private Double weight;

    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }
}