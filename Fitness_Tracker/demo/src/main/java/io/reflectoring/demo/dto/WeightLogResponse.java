package io.reflectoring.demo.dto;

import java.time.LocalDate;

public class WeightLogResponse {
    private Long id;
    private LocalDate date;
    private double weight;
    private Long userId;

    public WeightLogResponse(Long id, LocalDate date, double weight, Long userId) {
        this.id = id;
        this.date = date;
        this.weight = weight;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getWeight() {
        return weight;
    }

    public Long getUserId() {
        return userId;
    }
}