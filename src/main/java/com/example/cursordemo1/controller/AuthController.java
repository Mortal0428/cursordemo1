package com.example.cursordemo1.controller;

import com.example.cursordemo1.dto.ApiResponse;
import com.example.cursordemo1.dto.UserLoginDto;
import com.example.cursordemo1.dto.UserRegistrationDto;
import com.example.cursordemo1.entity.User;
import com.example.cursordemo1.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {
    
    private final AuthService authService;
    
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<Map<String, Object>>> login(@Valid @RequestBody UserLoginDto loginDto) {
        try {
            // 获取登录结果，包含token和用户信息
            Map<String, Object> loginResult = authService.loginWithUserInfo(loginDto);
            
            return ResponseEntity.ok(ApiResponse.success("登录成功", loginResult));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<User>> register(@Valid @RequestBody UserRegistrationDto registrationDto) {
        try {
            User user = authService.register(registrationDto);
            return ResponseEntity.ok(ApiResponse.success("注册成功", user));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<String>> logout(@RequestHeader("Authorization") String token) {
        try {
            authService.logout(token);
            return ResponseEntity.ok(ApiResponse.success("退出成功", "已成功退出"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
}
