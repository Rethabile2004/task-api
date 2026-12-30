package com.siase.todo.service.impl;

import com.siase.todo.dtos.UserLoginRequestDto;
import com.siase.todo.dtos.UserLoginResponseDto;
import com.siase.todo.dtos.UserRegisterRequestDto;
import com.siase.todo.dtos.UserRegisterResponseDto;
import com.siase.todo.entity.User;
import com.siase.todo.repository.UserRepository;
import com.siase.todo.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    @Override
    public UserRegisterResponseDto regiser(UserRegisterRequestDto registerDto) {
        String trimmedEmail = registerDto.email().trim().toLowerCase();
       if(repository.existsByEmail(trimmedEmail)){
           throw new ResponseStatusException(HttpStatus.CONFLICT,"Email is already registered");
       }
        User user = new User();
       user.setEmail(trimmedEmail);
       user.setPasswordHash(passwordEncoder.encode(registerDto.password()));
       User saved = repository.save(user);

        return mapToResponse(saved);
    }

    @Override
    public UserLoginResponseDto login(UserLoginRequestDto requestDto) {
        String trimmedEmail = requestDto.email().trim().toLowerCase();

        User user = repository.findByEmail(trimmedEmail).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid email or password")
        );

        if(!passwordEncoder.matches(requestDto.password(),user.getPasswordHash())){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid password or email");
        }

        String token ="TODO TOKEN PLACEHOLDER";
        return new UserLoginResponseDto(token,"Bearer",mapToResponse(user));
    }

    private UserRegisterResponseDto mapToResponse(User user){
        return new UserRegisterResponseDto(user.getId(),user.getEmail());
    }
}
