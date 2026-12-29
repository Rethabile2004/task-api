package com.siase.todo.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTodoRequest(
        @NotBlank
        @Size(max = 100)
        String title,
        @Size(max = 255)
        String description) {
}

