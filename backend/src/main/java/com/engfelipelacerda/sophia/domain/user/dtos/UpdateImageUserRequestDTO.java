package com.engfelipelacerda.sophia.domain.user.dtos;

import jakarta.validation.constraints.NotBlank;
import org.springframework.web.multipart.MultipartFile;

public record UpdateImageUserRequestDTO(@NotBlank MultipartFile image) { }
