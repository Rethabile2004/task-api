package com.siase.task.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TaskCreateRequestDto(
        @NotBlank
        @Size(max = 100)
        String title,
        @Size(max = 255)
        @NotNull(message = "Description must not be null")
        String description) {

}

