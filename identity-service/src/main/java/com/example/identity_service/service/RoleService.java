package com.example.identity_service.service;

import com.example.identity_service.dto.CreateUserRequestDto;
import com.example.identity_service.dto.RoleResponseDto;
import com.example.identity_service.dto.UpdateUserRequestDto;
import com.example.identity_service.dto.UserResponseDto;

import java.util.Set;
import java.util.UUID;

public interface RoleService {
    RoleService getRoleById(UUID id);

    Set<RoleResponseDto> getAllRole();

    RoleResponseDto addRole(CreateR userDto);

    UserResponseDto updateUser(UUID id, UpdateUserRequestDto userDto);
}
