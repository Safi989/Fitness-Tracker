package io.reflectoring.demo.repository;

import io.reflectoring.demo.entity.WeightLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WeightLogRepository extends JpaRepository<WeightLog, Long> {
    List<WeightLog> findByUser_Id(Long userId);
}