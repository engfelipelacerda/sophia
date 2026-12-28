package com.engfelipelacerda.sophia.domain.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.multipart.MultipartFile;

public record PartialUpdateUserRequestDTO(
        @Size(
                min = 2,
                max = 255,
                message = "name must be between 2 and 255 characters long."
        ) String name,

        @Email @Size(
                min = 3,
                max = 255,
                message = "email must be between 3 and 255 characters long."
        ) String email,

        MultipartFile image)
{ }
