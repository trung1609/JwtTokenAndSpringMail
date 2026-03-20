package com.api.jwt_token.service.impl;

import com.api.jwt_token.dto.response.JwtResponse;
import com.api.jwt_token.dto.request.LoginRequest;
import com.api.jwt_token.dto.request.UserRegister;
import com.api.jwt_token.entity.User;
import com.api.jwt_token.exception.ResourceConflictException;
import com.api.jwt_token.repository.UserRepository;
import com.api.jwt_token.security.jwt.JwtProvider;
import com.api.jwt_token.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtProvider jwtProvider;

    @Value("${jwt_expire}")
    private long expired;


    @Override
    public String registerUser(UserRegister userRegister) throws ResourceConflictException {
        if (userRepository.findByUsername(userRegister.getUsername()).isPresent()) {
            throw new ResourceConflictException("Username is already taken");
        }


        User user = new User();
        user.setUsername(userRegister.getUsername());
        user.setPassword(passwordEncoder.encode(userRegister.getPassword()));
        user.setFullName(userRegister.getFullName());

        if (userRegister.getRole() == null || userRegister.getRole().isEmpty()) {
            user.setRole("USER");
        } else {
            user.setRole(userRegister.getRole());
        }
        user.setEnabled(true);
        userRepository.save(user);
        return "User registered successfully";
    }

    @Override
    public JwtResponse login(LoginRequest loginRequest) throws Exception {
        Authentication authentication = null;
        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );
        } catch (AuthenticationException e) {
            throw new ResourceConflictException("Invalid username or password");
        }
        String accessToken = jwtProvider.generateAccessToken(loginRequest.getUsername());
        String refreshToken = jwtProvider.generateRefreshToken(loginRequest.getUsername());

        return JwtResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .expired(new Date(new Date().getTime() + expired))
                .user(userRepository.findByUsername(loginRequest.getUsername()).orElseThrow(() -> new NoSuchElementException("User not found")))
                .build();
    }

}
