package com.likelion.project1.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.likelion.project1.common.ApiResponse;
import com.likelion.project1.dto.SignupRequest;
import com.likelion.project1.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping("/api/auth")
@RequiredArgsConstructor 
public class AuthController {
    
    private final AuthService authService;

    @PostMapping("/signup")
    public ApiResponse<Long> signup(@RequestBody SignupRequest signupRequest){
        return ApiResponse.ok(authService.addUser(signupRequest));

    }
}
