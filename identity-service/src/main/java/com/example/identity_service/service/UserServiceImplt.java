package com.example.identity_service.service;

import com.example.identity_service.dto.CreateUserRequestDto;
import com.example.identity_service.dto.UpdateUserRequestDto;
import com.example.identity_service.dto.UserResponseDto;
import com.example.identity_service.identity.Role;
import com.example.identity_service.identity.User;
import com.example.identity_service.identity.UserRole;
import com.example.identity_service.repository.RoleRepository;
import com.example.identity_service.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class UserServiceImplt implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    @Override
    @Transactional(readOnly = true)
    public UserResponseDto getUserById(UUID id) {
        return UserResponseDto.from(findUserById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Set<UserResponseDto> getAllUser() {
        return userRepository.findAll()
                .stream()
                .map(UserResponseDto::from)
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    @Override
    @Transactional
    public UserResponseDto addUser(CreateUserRequestDto userDto) {
        User user = mapperToEntity(userDto);

        return UserResponseDto.from(
                userRepository.save(user)
        );
    }

    @Override
    @Transactional
    public UserResponseDto updateUser(UUID id, UpdateUserRequestDto userDto) {
        User user = findUserById(id);

        user.setName(userDto.name());
        user.setLastName(userDto.lastName());
        user.setEmail(userDto.email());
        user.setPhone(userDto.phone());

        return UserResponseDto.from(
                userRepository.save(user)
        );
    }

    private User mapperToEntity(CreateUserRequestDto createUserRequestDto) {

        User user = User.builder()
                .name(createUserRequestDto.name())
                .lastName(createUserRequestDto.lastName())
                .phone(createUserRequestDto.phone())
                .email(createUserRequestDto.email())
                .build();

        Set<UserRole> userRoles = createUserRequestDto.roleIds()
                .stream()
                .map(roleId -> createUserRole(user, roleId))
                .collect(Collectors.toSet());

        user.getUserRole().addAll(userRoles);

        return user;
    }

    private UserRole createUserRole(User user, UUID idRole) {

        Role role = findRoleById(idRole);

        return UserRole.builder()
                .user(user)
                .role(role)
                .build();
    }

    private User findUserById(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "usuario no encontrado: " + id
                        )
                );
    }

    private Role findRoleById(UUID idRole) {
        return roleRepository.findById(idRole)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "role no encontrado: " + idRole
                        )
                );
    }
}