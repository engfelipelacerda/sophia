package com.engfelipelacerda.sophia.controllers;

import com.engfelipelacerda.sophia.domain.user.CreateUserRequestDTO;
import com.engfelipelacerda.sophia.domain.user.UserResponseDTO;
import com.engfelipelacerda.sophia.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> create(@RequestBody CreateUserRequestDTO createUserRequestDTO) {
        return service.create(createUserRequestDTO);
    }
}
