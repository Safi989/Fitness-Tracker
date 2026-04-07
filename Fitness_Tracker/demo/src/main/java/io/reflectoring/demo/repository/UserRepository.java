package io.reflectoring.demo.repository;

import io.reflectoring.demo.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}