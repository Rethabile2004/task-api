package com.siase.todo.service;

import com.siase.todo.dtos.UserLoginRequestDto;
import com.siase.todo.dtos.UserLoginResponseDto;
import com.siase.todo.dtos.UserRegisterRequestDto;
import com.siase.todo.dtos.UserRegisterResponseDto;

public interface IUserService {
    UserRegisterResponseDto regiser(UserRegisterRequestDto registerDto);
    UserLoginResponseDto login(UserLoginRequestDto requestDto);
}
