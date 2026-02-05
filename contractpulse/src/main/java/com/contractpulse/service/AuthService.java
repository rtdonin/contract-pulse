package com.contractpulse.service;

import com.contractpulse.dto.AuthResponse;
import com.contractpulse.dto.LoginRequest;
import com.contractpulse.dto.RegisterRequest;
import com.contractpulse.dto.UserResponse;
import com.contractpulse.entity.User;
import com.contractpulse.exception.UnauthorizedException;
import com.contractpulse.mapper.UserMapper;
import com.contractpulse.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserService userService;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthResponse register(RegisterRequest request) {
        UserResponse userResponse = userService.createUser(request);
        String token = jwtTokenProvider.generateToken(userResponse.getEmail());

        return AuthResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .user(userResponse)
                .build();
    }

    public AuthResponse login(LoginRequest request) {
        User user = userService.findByEmail(request.getEmail());

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new UnauthorizedException("Invalid email or password");
        }

        String token = jwtTokenProvider.generateToken(user.getEmail());
        UserResponse userResponse = userMapper.toResponse(user);

        return AuthResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .user(userResponse)
                .build();
    }
}