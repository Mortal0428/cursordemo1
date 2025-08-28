package com.example.cursordemo1.security;

import com.example.cursordemo1.entity.User;
import com.example.cursordemo1.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        try {
            System.out.println("CustomUserDetailsService: 查找用户 " + username);
            User user = userService.findByUsername(username);
            System.out.println("CustomUserDetailsService: 找到用户 " + user.getUsername() + ", 角色: " + user.getRole() + ", 状态: " + user.getStatus());
            System.out.println("CustomUserDetailsService: 密码哈希前20位: " + user.getPassword().substring(0, Math.min(20, user.getPassword().length())));
            
            // 密码验证测试（调试完成，已注释）
            // System.out.println("密码验证测试:");
            // System.out.println("  123456 验证结果: " + passwordEncoder.matches("123456", user.getPassword()));
            // System.out.println("  admin123 验证结果: " + passwordEncoder.matches("admin123", user.getPassword()));
            // System.out.println("  admin 验证结果: " + passwordEncoder.matches("admin", user.getPassword()));
            
            if (user.getStatus() == User.UserStatus.DISABLED) {
                throw new UsernameNotFoundException("用户已被禁用");
            }
            
            UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
            );
            
            System.out.println("CustomUserDetailsService: 创建UserDetails成功，权限: ROLE_" + user.getRole().name());
            return userDetails;
        } catch (Exception e) {
            System.err.println("CustomUserDetailsService: 查找用户失败 " + username + ", 错误: " + e.getMessage());
            e.printStackTrace();
            throw new UsernameNotFoundException("用户不存在: " + username);
        }
    }
}
