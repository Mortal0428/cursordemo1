package com.example.cursordemo1.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * 密码生成工具类
 * 用于生成BCrypt加密的密码哈希值
 */
public class PasswordGenerator {
    
    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    
    public static void main(String[] args) {
        // 生成默认管理员账户的密码哈希
        String adminPassword = "admin123";
        String managerPassword = "manager123";
        
        String adminHash = encoder.encode(adminPassword);
        String managerHash = encoder.encode(managerPassword);
        
        System.out.println("=== 密码哈希生成结果 ===");
        System.out.println("admin123 -> " + adminHash);
        System.out.println("manager123 -> " + managerHash);
        
        // 验证密码
        System.out.println("\n=== 密码验证测试 ===");
        System.out.println("admin123 验证结果: " + encoder.matches(adminPassword, adminHash));
        System.out.println("manager123 验证结果: " + encoder.matches(managerPassword, managerHash));
        
        // 生成SQL更新语句
        System.out.println("\n=== SQL更新语句 ===");
        System.out.println("-- 更新admin用户密码");
        System.out.println("UPDATE users SET password = '" + adminHash + "' WHERE username = 'admin';");
        System.out.println("\n-- 更新manager用户密码");
        System.out.println("UPDATE users SET password = '" + managerHash + "' WHERE username = 'manager';");
    }
}






