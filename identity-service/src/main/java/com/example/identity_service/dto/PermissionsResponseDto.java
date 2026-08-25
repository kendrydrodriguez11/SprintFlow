package com.example.identity_service.dto;

import com.example.identity_service.identity.Permissions;

import java.util.UUID;

public record PermissionsResponseDto(
        UUID id,
        String name
) {
    public static PermissionsResponseDto from(Permissions permissions) {
        return new PermissionsResponseDto(permissions.getId(), permissions.getName());
    }
}
