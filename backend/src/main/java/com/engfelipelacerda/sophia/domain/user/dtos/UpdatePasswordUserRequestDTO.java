package com.engfelipelacerda.sophia.domain.user.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdatePasswordUserRequestDTO(
        @NotBlank String currentPassword,
        @NotBlank @Size(
                min = 8,
                max = 72,
                message = "Password must be between 8 and 72 characters long."
        ) String newPassword)
{ }
