package io.reflectoring.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class CreateExerciseRequest {
    @NotBlank(message = "exerciseName is required")
    private String exerciseName;

    @Positive(message = "sets must be > 0")
    private int sets;

    @Positive(message = "reps must be > 0")
    private int reps;

    @PositiveOrZero(message = "weight must be >= 0")
    private double weight;

    public CreateExerciseRequest() {}

    public String getExerciseName() { return exerciseName; }
    public void setExerciseName(String exerciseName) { this.exerciseName = exerciseName; }

    public int getSets() { return sets; }
    public void setSets(int sets) { this.sets = sets; }

    public int getReps() { return reps; }
    public void setReps(int reps) { this.reps = reps; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
}