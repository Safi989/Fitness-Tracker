package io.reflectoring.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "calorie_logs")
public class CalorieLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // day this entry belongs to
    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private Integer calories;

    private String note;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public CalorieLog() {}

    public CalorieLog(User user, LocalDate date, Integer calories, String note) {
        this.user = user;
        this.date = date;
        this.calories = calories;
        this.note = note;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public LocalDate getDate() { return date; }
    public Integer getCalories() { return calories; }
    public String getNote() { return note; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public User getUser() { return user; }

    public void setDate(LocalDate date) { this.date = date; }
    public void setCalories(Integer calories) { this.calories = calories; }
    public void setNote(String note) { this.note = note; }
}