package com.api.jwt_token.service;


import com.api.jwt_token.dto.response.JwtResponse;
import com.api.jwt_token.dto.request.LoginRequest;
import com.api.jwt_token.dto.request.UserRegister;
import com.api.jwt_token.exception.ResourceConflictException;

public interface AuthService {
    String registerUser(UserRegister userRegister) throws ResourceConflictException;
    JwtResponse login(LoginRequest loginRequest) throws Exception;
}
