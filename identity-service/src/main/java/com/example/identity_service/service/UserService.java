package com.example.identity_service.service;

import com.example.identity_service.dto.CreateUserRequestDto;
import com.example.identity_service.dto.UpdateUserRequestDto;
import com.example.identity_service.dto.UserResponseDto;

import java.util.Set;
import java.util.UUID;

public interface UserService {

    UserResponseDto getUserById(UUID id);

    Set<UserResponseDto> getAllUser();

    UserResponseDto addUser(CreateUserRequestDto userDto);

    UserResponseDto updateUser(UUID id, UpdateUserRequestDto userDto);
}
