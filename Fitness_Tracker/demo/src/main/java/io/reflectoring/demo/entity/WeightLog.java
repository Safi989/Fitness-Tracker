package io.reflectoring.demo.entity;

import io.reflectoring.demo.entity.User;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class WeightLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;
    private double weight;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public WeightLog() {}

    public WeightLog(User user, LocalDate date, double weight) {
        this.user = user;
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setDate(LocalDate now) {
        this.date = now;
    }
}
