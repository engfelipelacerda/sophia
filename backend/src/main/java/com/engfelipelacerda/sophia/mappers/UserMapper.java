package com.engfelipelacerda.sophia.mappers;

import com.engfelipelacerda.sophia.domain.user.*;
import com.engfelipelacerda.sophia.domain.user.dtos.CreateUserRequestDTO;
import com.engfelipelacerda.sophia.domain.user.dtos.PartialUpdateUserRequestDTO;
import com.engfelipelacerda.sophia.domain.user.dtos.UpdateUserRequestDTO;
import com.engfelipelacerda.sophia.domain.user.dtos.UserResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User createUserRequestDTOToEntity(CreateUserRequestDTO createUserRequestDTO, String hashedPassword) {
        return new User(createUserRequestDTO.name(), createUserRequestDTO.email(), hashedPassword);
    }

    public UserResponseDTO entityToUserResponseDTO(User user) {
        return new UserResponseDTO(user.getId(), user.getName(), user.getEmail(), user.getProfilePictureKey(), user.getCreatedAt(), user.getUpdatedAt());
    }

    public void updateUserFromDTO(UpdateUserRequestDTO updateUserRequestDTO, User user) {
        user.setName(updateUserRequestDTO.name());
        user.setEmail(updateUserRequestDTO.email());
    }

    public void partialUpdateUserFromDTO(PartialUpdateUserRequestDTO partialUpdateUserRequestDTO, User user) {
        if(partialUpdateUserRequestDTO.name() != null && !partialUpdateUserRequestDTO.name().isBlank()) {
            user.setName(partialUpdateUserRequestDTO.name());
        }
        if(partialUpdateUserRequestDTO.email() != null && !partialUpdateUserRequestDTO.email().isBlank()) {
            user.setEmail(partialUpdateUserRequestDTO.email());
        }
    }

    public void updatePassword(String hashedPassword, User user) {
        user.setPassword(hashedPassword);
    }
}
