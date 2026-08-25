package com.example.identity_service.controller;


import com.example.identity_service.dto.UserResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;


@AllArgsConstructor
@RestController
@RequestMapping("/api/user/{id}")
public class UserController {
    private final
    @GetMapping
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable UUID id){
        ResponseEntity.ok()
    }
}
