package com.example.todo.user.services;

import com.example.todo.common.enums.Role;
import com.example.todo.common.exception.BadRequestException;
import com.example.todo.common.exception.ResourceNotFoundException;
import com.example.todo.user.entities.User;
import com.example.todo.user.repositories.UserRepository;
import com.example.todo.user.dto.CreateUserRequest;
import com.example.todo.user.dto.UpdateUserRequest;
import com.example.todo.user.dto.UserResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse createUser(CreateUserRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException(
                    "A user with this email already exists"
            );
        }

        User user = new User(
                request.getName(),
                request.getEmail(),
                request.getPassword(),
                Role.USER
        );

        User savedUser = userRepository.save(user);

        return toResponse(savedUser);
    }

    public List<UserResponse> getUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public UserResponse getUserById(UUID id) {

        User user = findUserById(id);

        return toResponse(user);
    }

    public UserResponse updateUser(
            UUID id,
            UpdateUserRequest request
    ) {

        User user = findUserById(id);

        if (request.getName() != null) {
            user.setName(request.getName());
        }

        if (request.getEmail() != null) {

            if (
                    !request.getEmail().equalsIgnoreCase(user.getEmail())
                    && userRepository.existsByEmail(request.getEmail())
            ) {
                throw new BadRequestException(
                        "A user with this email already exists"
                );
            }

            user.setEmail(request.getEmail());
        }

        if (request.getPassword() != null) {
            user.setPassword(request.getPassword());
        }

        User updatedUser = userRepository.save(user);

        return toResponse(updatedUser);
    }

    public void deleteUser(UUID id) {

        User user = findUserById(id);

        userRepository.delete(user);
    }

    private User findUserById(UUID id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + id
                        )
                );
    }

    private UserResponse toResponse(User user) {

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.isEnabled(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}