package com.siase.task.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TaskUpdateRequestDto(
        @NotBlank
        @Size(max = 100)
        String title,
        @NotNull
        @Size(max = 255)
        String description,
        @NotNull
        Boolean completed
) {
}
