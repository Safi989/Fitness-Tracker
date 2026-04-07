package io.reflectoring.demo.dto;

import java.time.LocalDate;

public class WeightLogResponse {
    private Long id;
    private LocalDate date;
    private double weight;

    public WeightLogResponse(Long id, LocalDate date, double weight) {
        this.id = id;
        this.date = date;
        this.weight = weight;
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
}
