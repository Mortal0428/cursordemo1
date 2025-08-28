package com.example.cursordemo1.service;

import com.example.cursordemo1.dto.UserLoginDto;
import com.example.cursordemo1.dto.UserRegistrationDto;
import com.example.cursordemo1.entity.User;

import java.util.Map;

public interface AuthService {
    
    String login(UserLoginDto loginDto);
    
    Map<String, Object> loginWithUserInfo(UserLoginDto loginDto);
    
    User register(UserRegistrationDto registrationDto);
    
    void logout(String token);
}


