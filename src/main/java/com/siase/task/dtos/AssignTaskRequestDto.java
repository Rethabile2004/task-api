package com.siase.task.dtos;

import jakarta.validation.constraints.NotNull;

public record AssignTaskRequestDto(@NotNull Long userId) {
}
