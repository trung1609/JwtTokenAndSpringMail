package com.api.jwt_token.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class ApiControllerTest {

    @GetMapping("/admin/test")
    public String testAdmin(){
        return "Test success with role Admin";
    }

    @GetMapping("/user/test")
    public String testUser(){
        return "Test success with role User";
    }

    @GetMapping("/admin-user/test")
    public String testAdminUser(){
        return "Test success with role Admin and User";
    }
}
