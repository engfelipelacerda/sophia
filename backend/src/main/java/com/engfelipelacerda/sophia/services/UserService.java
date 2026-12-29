package com.engfelipelacerda.sophia.services;

import com.engfelipelacerda.sophia.domain.common.ErrorResponse;
import com.engfelipelacerda.sophia.domain.user.*;
import com.engfelipelacerda.sophia.domain.user.dtos.*;
import com.engfelipelacerda.sophia.exceptions.IncorrectCurrentPasswordException;
import com.engfelipelacerda.sophia.exceptions.NewPasswordMustBeDifferentException;
import com.engfelipelacerda.sophia.exceptions.UserAlreadyExistsException;
import com.engfelipelacerda.sophia.exceptions.UserNotFoundException;
import com.engfelipelacerda.sophia.mappers.UserMapper;
import com.engfelipelacerda.sophia.repositories.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.net.URI;
import java.util.List;
import java.util.UUID;

@Service
public class UserService {
    private final UserRepository repository;
    private final UserMapper mapper;
    private final PasswordEncoder encoder;

    public UserService(UserRepository repository, UserMapper mapper, PasswordEncoder encoder) {
        this.repository = repository;
        this.mapper = mapper;
        this.encoder = encoder;
    }

    public ResponseEntity<UserResponseDTO> create(CreateUserRequestDTO createUserRequestDTO) {
        if(repository.existsByEmail(createUserRequestDTO.email())) {
            throw new UserAlreadyExistsException(createUserRequestDTO.email());
        }
        String hashedPassword = encoder.encode(createUserRequestDTO.password());
        User user = mapper.createUserRequestDTOToEntity(createUserRequestDTO, hashedPassword);
        User userSaved = repository.save(user);
        URI location = URI.create("/api/users/" + userSaved.getId());
        UserResponseDTO userResponseDTO = mapper.entityToUserResponseDTO(userSaved);
        return ResponseEntity.created(location).body(userResponseDTO);
    }

    public ResponseEntity<List<UserResponseDTO>> list() {
        List<User> list = repository.findAll();
        List<UserResponseDTO> listUserResponse = list.stream().map(mapper::entityToUserResponseDTO).toList();
        return ResponseEntity.ok(listUserResponse);
    }

    public ResponseEntity<UserResponseDTO> listOne(UUID id) {
        User userFound = repository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        UserResponseDTO userFoundResponse = mapper.entityToUserResponseDTO(userFound);
        return ResponseEntity.ok(userFoundResponse);
    }

    public ResponseEntity<Void> delete(UUID id) {
        User user = repository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        repository.delete(user);
        return ResponseEntity.noContent().build();
    }

    public ResponseEntity<UserResponseDTO> update(UUID id, UpdateUserRequestDTO updateUserRequestDTO) {
        User user = repository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        if(repository.existsByEmailAndIdNot(updateUserRequestDTO.email(), id)) {
            throw new UserAlreadyExistsException(updateUserRequestDTO.email());
        }
        mapper.updateUserFromDTO(updateUserRequestDTO, user);
        User updateUser = repository.save(user);
        UserResponseDTO userResponseDTO = mapper.entityToUserResponseDTO(updateUser);
        return ResponseEntity.ok(userResponseDTO);
    }

    public ResponseEntity<UserResponseDTO> partialUpdate(UUID id, PartialUpdateUserRequestDTO partialUpdateUserRequestDTO) {
        User user = repository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        if(partialUpdateUserRequestDTO.email() != null && !partialUpdateUserRequestDTO.email().isBlank()) {
            if(repository.existsByEmailAndIdNot(partialUpdateUserRequestDTO.email(), id)) {
                throw new UserAlreadyExistsException(partialUpdateUserRequestDTO.email());
            }
        }
        mapper.partialUpdateUserFromDTO(partialUpdateUserRequestDTO, user);
        User updateUser = repository.save(user);
        UserResponseDTO userResponseDTO = mapper.entityToUserResponseDTO(updateUser);
        return ResponseEntity.ok(userResponseDTO);
    }

    public ResponseEntity<ErrorResponse> changePassword(UUID id, UpdatePasswordUserRequestDTO updatePasswordUserRequestDTO) {
        User user = repository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        if(!encoder.matches(updatePasswordUserRequestDTO.currentPassword(), user.getPassword())) {
            throw new IncorrectCurrentPasswordException();
        }
        if(encoder.matches(updatePasswordUserRequestDTO.newPassword(), user.getPassword())) {
            throw new NewPasswordMustBeDifferentException();
        }
        String hashedPassword = encoder.encode(updatePasswordUserRequestDTO.newPassword());
        mapper.updatePassword(hashedPassword, user);
        repository.save(user);
        return ResponseEntity.noContent().build();
    }
}
