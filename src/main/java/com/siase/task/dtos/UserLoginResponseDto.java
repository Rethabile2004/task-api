package com.siase.task.dtos;

public record UserLoginResponseDto(
        String token,
        String tokenType,
        UserRegisterResponseDto user
) {
}
