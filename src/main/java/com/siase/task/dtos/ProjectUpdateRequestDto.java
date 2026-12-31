package com.siase.task.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProjectUpdateRequestDto(@NotBlank @Size(max = 100) String name) {
}
