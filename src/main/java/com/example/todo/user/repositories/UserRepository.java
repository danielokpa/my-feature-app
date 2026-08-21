package com.example.todo.user.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.todo.user.entities.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}