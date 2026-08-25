package com.example.identity_service.dto;

import com.example.identity_service.identity.User;
import com.example.identity_service.identity.UserRole;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public record UserResponseDto(
        UUID id,
        String name,
        String lastName,
        String email,
        String phone,
        Set<String> roles
) {
    public static UserResponseDto from(User user) {
        Set<UserRole> userRoles = user.getUserRole();
        return new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getLastName(),
                user.getEmail(),
                user.getPhone(),
                userRoles == null ? Set.of() : userRoles.stream()
                        .map(userRole -> userRole.getRole().getName())
                        .collect(Collectors.toUnmodifiableSet())
        );
    }
}
