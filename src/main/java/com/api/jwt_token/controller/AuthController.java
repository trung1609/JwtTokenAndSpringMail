package com.api.jwt_token.controller;

import com.api.jwt_token.dto.request.FormRequest;
import com.api.jwt_token.dto.request.LoginRequest;
import com.api.jwt_token.dto.request.UserRegister;
import com.api.jwt_token.dto.response.ApiResponse;
import com.api.jwt_token.exception.ResourceConflictException;
import com.api.jwt_token.service.AuthService;
import com.api.jwt_token.util.MailService;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private MailService mailService;

    @GetMapping
    public ResponseEntity<String> hello() {
        return new ResponseEntity<>("Hello, World!", HttpStatus.OK);
    }

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<?>> registerUser(@Valid @RequestBody UserRegister userRegister) throws ResourceConflictException {
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "User registered successfully",
                authService.registerUser(userRegister),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<?>> loginUser(@RequestBody LoginRequest loginRequest) throws Exception {
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Login successful",
                authService.login(loginRequest),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

//    @PostMapping("/refresh")
//    public ResponseEntity<ApiResponse<?>> refreshToken(@RequestParam String token) throws Exception {
//        return new ResponseEntity<>(new ApiResponse<>(
//                true,
//                "Token refreshed successfully",
//                authService.refreshToken(token),
//                HttpStatus.OK
//        ), HttpStatus.OK);
//    }

    @PostMapping("/mail")
    public String sendMail(
            @RequestParam String to,
            @RequestParam String subject,
            @RequestParam String content
    ){
        mailService.sendEmailNormal(to, subject, content);
        return "Mail sent successfully";
    }

    @PostMapping("/mail-pro")
    public String sendMailPro(@ModelAttribute FormRequest formRequest) throws MessagingException, IOException {
        mailService.sendMailPro(formRequest);
        return "Mail sent successfully";
    }
}
