package com.example.cursordemo1.service.impl;

import com.example.cursordemo1.dto.UserRegistrationDto;
import com.example.cursordemo1.dto.UserUpdateDto;
import com.example.cursordemo1.entity.User;
import com.example.cursordemo1.repository.UserRepository;
import com.example.cursordemo1.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    public User registerUser(UserRegistrationDto registrationDto) {
        // 检查用户名是否已存在
        if (userRepository.existsByUsername(registrationDto.getUsername())) {
            throw new RuntimeException("用户名已存在");
        }
        
        // 检查邮箱是否已存在
        if (registrationDto.getEmail() != null && userRepository.existsByEmail(registrationDto.getEmail())) {
            throw new RuntimeException("邮箱已存在");
        }
        
        // 检查密码确认
        if (!registrationDto.getPassword().equals(registrationDto.getConfirmPassword())) {
            throw new RuntimeException("两次输入的密码不一致");
        }
        
        User user = new User();
        user.setUsername(registrationDto.getUsername());
        user.setPassword(passwordEncoder.encode(registrationDto.getPassword()));
        user.setRealName(registrationDto.getRealName());
        user.setEmail(registrationDto.getEmail());
        user.setPhone(registrationDto.getPhone());
        user.setStatus(User.UserStatus.ENABLED);
        user.setRole(User.UserRole.USER);
        
        return userRepository.save(user);
    }
    
    @Override
    public User createUser(UserUpdateDto userDto) {
        // 检查用户名是否已存在
        if (userRepository.existsByUsername(userDto.getUsername())) {
            throw new RuntimeException("用户名已存在");
        }
        
        // 检查邮箱是否已存在
        if (userDto.getEmail() != null && userRepository.existsByEmail(userDto.getEmail())) {
            throw new RuntimeException("邮箱已存在");
        }
        
        User user = new User();
        user.setUsername(userDto.getUsername());
        if (userDto.getPassword() != null && !userDto.getPassword().trim().isEmpty()) {
            user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        } else {
            throw new RuntimeException("密码不能为空");
        }
        user.setRealName(userDto.getRealName());
        user.setEmail(userDto.getEmail());
        user.setPhone(userDto.getPhone());
        user.setStatus(userDto.getStatus() != null ? userDto.getStatus() : User.UserStatus.ENABLED);
        user.setRole(userDto.getRole() != null ? userDto.getRole() : User.UserRole.USER);
        
        return userRepository.save(user);
    }
    
    @Override
    @Transactional(readOnly = true)
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
    }
    
    @Override
    @Transactional(readOnly = true)
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<User> findAllUsers(String username, String realName, String email, 
                                 User.UserStatus status, User.UserRole role, Pageable pageable) {
        return userRepository.findByConditions(username, realName, email, status, role, pageable);
    }
    
    @Override
    public User updateUser(Long id, UserUpdateDto updateDto) {
        User user = findById(id);
        
        // 不允许更新用户名
        if (updateDto.getRealName() != null) {
            user.setRealName(updateDto.getRealName());
        }
        if (updateDto.getEmail() != null) {
            // 检查邮箱是否已被其他用户使用
            if (!updateDto.getEmail().equals(user.getEmail()) && 
                userRepository.existsByEmail(updateDto.getEmail())) {
                throw new RuntimeException("邮箱已被其他用户使用");
            }
            user.setEmail(updateDto.getEmail());
        }
        if (updateDto.getPhone() != null) {
            user.setPhone(updateDto.getPhone());
        }
        // 更新密码（如果提供）
        if (updateDto.getPassword() != null && !updateDto.getPassword().trim().isEmpty()) {
            user.setPassword(passwordEncoder.encode(updateDto.getPassword()));
        }
        // 更新角色（如果提供）
        if (updateDto.getRole() != null) {
            user.setRole(updateDto.getRole());
        }
        // 更新状态（如果提供）
        if (updateDto.getStatus() != null) {
            user.setStatus(updateDto.getStatus());
        }
        
        return userRepository.save(user);
    }
    
    @Override
    public void deleteUser(Long id) {
        User user = findById(id);
        userRepository.delete(user);
    }
    
    @Override
    public void updateUserStatus(Long id, User.UserStatus status) {
        User user = findById(id);
        user.setStatus(status);
        userRepository.save(user);
    }
    
    @Override
    public void updateLastLoginTime(Long id) {
        // 暂时注释掉，因为实体类中移除了lastLoginAt字段
        // User user = findById(id);
        // user.setLastLoginAt(LocalDateTime.now());
        // userRepository.save(user);
    }
}
