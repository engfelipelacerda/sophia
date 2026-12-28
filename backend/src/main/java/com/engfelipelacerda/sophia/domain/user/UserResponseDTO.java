package com.engfelipelacerda.sophia.domain.user;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserResponseDTO(
        UUID id, String name, String email, String profilePictureKey, LocalDateTime createdAt, LocalDateTime updatedAt)
{}
