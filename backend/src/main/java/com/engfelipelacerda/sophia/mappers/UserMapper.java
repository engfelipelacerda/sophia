package com.engfelipelacerda.sophia.mappers;

import com.engfelipelacerda.sophia.domain.user.CreateUserRequestDTO;
import com.engfelipelacerda.sophia.domain.user.User;
import com.engfelipelacerda.sophia.domain.user.UserResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toEntity(CreateUserRequestDTO createUserRequestDTO) {
        return new User(createUserRequestDTO.name(), createUserRequestDTO.email(), createUserRequestDTO.password());
    }

    public UserResponseDTO toResponse(User user) {
        return new UserResponseDTO(user.getId(), user.getName(), user.getEmail(), user.getProfilePictureKey(), user.getCreatedAt(), user.getUpdatedAt());
    }
}
