package com.example.identity_service.dto;

import com.example.identity_service.identity.Role;

import java.util.UUID;

public record RoleResponseDto(
        UUID id,
        String name
) {
    public static RoleResponseDto from(Role role) {
        return new RoleResponseDto(role.getId(), role.getName());
    }
}
