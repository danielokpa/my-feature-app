package com.example.todo.common.security;

public record AuthenticatedUser(
        String userId,
        String email,
        String role
) {
}