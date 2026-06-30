package io.reflectoring.demo.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class ExerciseLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "workout_id", nullable = false)
    @JsonBackReference
    private WorkoutLog workout;

    @Column(nullable = false)
    private String exerciseName;

    private int sets;
    private int reps;
    private double weight;

    public ExerciseLog() {}

    public ExerciseLog(String exerciseName, int sets, int reps, double weight) {
        this.exerciseName = exerciseName;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
    }

    // getters/setters
    public Long getId() { return id; }

    public WorkoutLog getWorkout() { return workout; }
    public void setWorkout(WorkoutLog workout) { this.workout = workout; }

    public String getExerciseName() { return exerciseName; }
    public void setExerciseName(String exerciseName) { this.exerciseName = exerciseName; }

    public int getSets() { return sets; }
    public void setSets(int sets) { this.sets = sets; }

    public int getReps() { return reps; }
    public void setReps(int reps) { this.reps = reps; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

}