package com.engfelipelacerda.sophia.controllers;

import com.engfelipelacerda.sophia.domain.common.ErrorResponse;
import com.engfelipelacerda.sophia.domain.user.dtos.*;
import com.engfelipelacerda.sophia.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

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

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> listOne(@PathVariable UUID id) {
        return service.listOne(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        return service.delete(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> update(@PathVariable UUID id, @RequestBody UpdateUserRequestDTO updateUserRequestDTO) {
        return service.update(id, updateUserRequestDTO);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserResponseDTO> partialUpdate(@PathVariable UUID id, @RequestBody PartialUpdateUserRequestDTO partialUpdateUserRequestDTO) {
        return service.partialUpdate(id, partialUpdateUserRequestDTO);
    }

    @PatchMapping("/{id}/password")
    public ResponseEntity<ErrorResponse> changePassword(@PathVariable UUID id, @RequestBody UpdatePasswordUserRequestDTO updatePasswordUserRequestDTO) {
        return service.changePassword(id, updatePasswordUserRequestDTO);
    }
}
