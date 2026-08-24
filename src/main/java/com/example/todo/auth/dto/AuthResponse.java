package com.example.todo.auth.dto;

import com.example.todo.common.enums.Role;

import java.util.UUID;

public record AuthResponse(
        String accessToken,
        String tokenType,
        UUID userId,
        String email,
        Role role
) {
}