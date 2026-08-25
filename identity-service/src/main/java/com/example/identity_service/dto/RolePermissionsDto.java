package com.example.identity_service.dto;

import com.example.identity_service.identity.RolePermissions;

import java.time.LocalDate;
import java.util.UUID;

public record RolePermissionsDto(
        UUID id,
        RoleResponseDto role,
        PermissionsResponseDto permission,
        LocalDate grantedAt
) {
    public static RolePermissionsDto from(RolePermissions rolePermissions) {
        return new RolePermissionsDto(
                rolePermissions.getId(),
                RoleResponseDto.from(rolePermissions.getRole()),
                PermissionsResponseDto.from(rolePermissions.getPermissions()),
                rolePermissions.getGrantedAt()
        );
    }
}
