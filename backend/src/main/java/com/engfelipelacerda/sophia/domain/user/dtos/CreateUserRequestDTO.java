package com.engfelipelacerda.sophia.domain.user.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.web.multipart.MultipartFile;

public record CreateUserRequestDTO(
        @NotBlank @Size(
                min = 2,
                max = 255,
                message = "name must be between 2 and 255 characters long."
        ) String name,

        @NotBlank @Email @Size(
                min = 3,
                max = 255,
                message = "email must be between 3 and 255 characters long."
        ) String email,

        @NotBlank
        @Size(
                min = 8,
                max = 72,
                message = "Password must be between 8 and 72 characters long."
        )
        String password,

        MultipartFile image
) {}
