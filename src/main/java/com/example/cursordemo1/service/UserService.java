package com.example.cursordemo1.service;

import com.example.cursordemo1.dto.UserRegistrationDto;
import com.example.cursordemo1.dto.UserUpdateDto;
import com.example.cursordemo1.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    
    User registerUser(UserRegistrationDto registrationDto);
    
    User createUser(UserUpdateDto userDto);
    
    User findByUsername(String username);
    
    User findById(Long id);
    
    Page<User> findAllUsers(String username, String realName, String email, 
                           User.UserStatus status, User.UserRole role, Pageable pageable);
    
    User updateUser(Long id, UserUpdateDto updateDto);
    
    void deleteUser(Long id);
    
    void updateUserStatus(Long id, User.UserStatus status);
    
    void updateLastLoginTime(Long id);
}
