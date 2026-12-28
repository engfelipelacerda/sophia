package com.engfelipelacerda.sophia.domain.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.web.multipart.MultipartFile;

public record CreateUserRequestDTO(
        @NotBlank String name,
        @NotBlank @Email String email,
        @NotBlank
        @Size(
                min = 8,
                max = 72,
                message = "Password must be between 8 and 72 characters long."
        )
        String password,
        MultipartFile image
) {}
