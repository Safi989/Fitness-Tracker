package io.reflectoring.demo.repository;

import io.reflectoring.demo.entity.CalorieLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface CalorieLogRepository extends JpaRepository<CalorieLog, Long> {

    List<CalorieLog> findByUserIdOrderByDateDescCreatedAtDesc(Long userId);

    List<CalorieLog> findByUserIdAndDateOrderByCreatedAtDesc(Long userId, LocalDate date);
}