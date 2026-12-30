package com.siase.todo.controller;

import com.siase.todo.dtos.UserLoginRequestDto;
import com.siase.todo.dtos.UserLoginResponseDto;
import com.siase.todo.dtos.UserRegisterRequestDto;
import com.siase.todo.dtos.UserRegisterResponseDto;
import com.siase.todo.service.IUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
    private final IUserService service;
    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto>register(
            @Valid @RequestBody UserRegisterRequestDto userRegisterRequestDto
            ){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.regiser(userRegisterRequestDto));
    }
    @PostMapping("/login")
    public ResponseEntity<UserLoginResponseDto>login(
            @Valid @RequestBody UserLoginRequestDto dto
    ){
        return ResponseEntity.ok(service.login(dto));
    }
}
