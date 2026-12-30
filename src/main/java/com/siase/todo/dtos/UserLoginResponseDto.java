package com.siase.todo.dtos;

public record UserLoginResponseDto(
        String token,
        String tokenType,
        UserRegisterResponseDto user
) {
}
