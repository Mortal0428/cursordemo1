package com.example.cursordemo1.service.impl;

import com.example.cursordemo1.dto.UserLoginDto;
import com.example.cursordemo1.dto.UserRegistrationDto;
import com.example.cursordemo1.entity.User;
import com.example.cursordemo1.service.AuthService;
import com.example.cursordemo1.service.UserService;
import com.example.cursordemo1.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final JwtUtil jwtUtil;
    
    @Override
    public String login(UserLoginDto loginDto) {
        try {
            System.out.println("开始登录验证，用户名: " + loginDto.getUsername());
            
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword())
            );
            
            System.out.println("认证成功，用户: " + authentication.getName());
            
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String token = jwtUtil.generateToken(userDetails);
            
            System.out.println("JWT令牌生成成功");
            
            // 更新最后登录时间（暂时注释掉，因为实体类中没有lastLoginAt字段）
            // User user = userService.findByUsername(loginDto.getUsername());
            // userService.updateLastLoginTime(user.getId());
            
            System.out.println("登录成功，跳过最后登录时间更新");
            
            return token;
        } catch (Exception e) {
            System.err.println("登录失败，错误信息: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("用户名或密码错误: " + e.getMessage());
        }
    }
    
    @Override
    public Map<String, Object> loginWithUserInfo(UserLoginDto loginDto) {
        try {
            System.out.println("开始登录验证，用户名: " + loginDto.getUsername());
            
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword())
            );
            
            System.out.println("认证成功，用户: " + authentication.getName());
            
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String token = jwtUtil.generateToken(userDetails);
            
            System.out.println("JWT令牌生成成功");
            
            // 获取用户信息
            User user = userService.findByUsername(loginDto.getUsername());
            
            // 构建返回结果
            Map<String, Object> result = new HashMap<>();
            result.put("token", token);
            result.put("type", "Bearer");
            result.put("user", user);
            
            System.out.println("登录成功，返回用户信息: " + user.getUsername() + ", 角色: " + user.getRole());
            
            return result;
        } catch (Exception e) {
            System.err.println("登录失败，错误信息: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("用户名或密码错误: " + e.getMessage());
        }
    }
    
    @Override
    public User register(UserRegistrationDto registrationDto) {
        return userService.registerUser(registrationDto);
    }
    
    @Override
    public void logout(String token) {
        // 这里可以实现令牌黑名单机制
        // 目前只是简单返回，实际项目中应该将令牌加入黑名单
    }
}
