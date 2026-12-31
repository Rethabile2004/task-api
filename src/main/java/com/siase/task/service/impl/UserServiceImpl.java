package com.siase.task.service.impl;

import com.siase.task.dtos.UserLoginRequestDto;
import com.siase.task.dtos.UserLoginResponseDto;
import com.siase.task.dtos.UserRegisterRequestDto;
import com.siase.task.dtos.UserRegisterResponseDto;
import com.siase.task.entity.User;
import com.siase.task.repository.UserRepository;
import com.siase.task.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements IUserService {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtEncoder jwtEncoder;
    @Override
    public UserRegisterResponseDto register(UserRegisterRequestDto registerDto) {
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

        Instant now = Instant.now();
        JwtClaimsSet jwtClaimsSet = JwtClaimsSet.builder().subject(user.getId().toString()).issuedAt(now).expiresAt(now.plus(1, ChronoUnit.HOURS)).build();

        JwsHeader jwsHeader = JwsHeader.with(MacAlgorithm.HS256).build();

        String token = jwtEncoder.encode(JwtEncoderParameters.from(jwsHeader, jwtClaimsSet)).getTokenValue();
        return new UserLoginResponseDto(token, "Bearer", mapToResponse(user));
    }

    private UserRegisterResponseDto mapToResponse(User user){
        return new UserRegisterResponseDto(user.getId(),user.getEmail());
    }
}
