package com.siase.todo.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateTodoRequest(
        @NotBlank
        @Size(max = 100)
        String title,
        @Size(max = 255)
        @NotNull(message = "Description must not be null")
        String description) {

}

