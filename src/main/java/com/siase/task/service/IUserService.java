package com.siase.task.service;

import com.siase.task.dtos.UserLoginRequestDto;
import com.siase.task.dtos.UserLoginResponseDto;
import com.siase.task.dtos.UserRegisterRequestDto;
import com.siase.task.dtos.UserRegisterResponseDto;

public interface IUserService {
    UserRegisterResponseDto register(UserRegisterRequestDto registerDto);
    UserLoginResponseDto login(UserLoginRequestDto requestDto);
}
