package com.engfelipelacerda.sophia.services;

import com.engfelipelacerda.sophia.domain.user.CreateUserRequestDTO;
import com.engfelipelacerda.sophia.domain.user.User;
import com.engfelipelacerda.sophia.domain.user.UserResponseDTO;
import com.engfelipelacerda.sophia.mappers.UserMapper;
import com.engfelipelacerda.sophia.repositories.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.net.URI;

@Service
public class UserService {
    private final UserRepository repository;
    private final UserMapper mapper;

    public UserService(UserRepository repository, UserMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public ResponseEntity<UserResponseDTO> create(CreateUserRequestDTO createUserRequestDTO) {
        User user = mapper.toEntity(createUserRequestDTO);
        User userSaved = repository.save(user);
        URI location = URI.create("/api/users/" + userSaved.getId());
        UserResponseDTO userResponseDTO = mapper.toResponse(userSaved);
        return ResponseEntity.created(location).body(userResponseDTO);
    }
}
