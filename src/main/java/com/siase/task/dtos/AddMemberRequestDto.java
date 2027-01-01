package com.siase.task.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AddMemberRequestDto(@NotBlank @Email String email) {
}
