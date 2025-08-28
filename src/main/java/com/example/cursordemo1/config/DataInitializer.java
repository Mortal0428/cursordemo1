package com.example.cursordemo1.config;

import com.example.cursordemo1.entity.User;
import com.example.cursordemo1.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
// import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {
    
    private final UserRepository userRepository;
    // private final PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        try {
            // 检查是否已存在超级管理员
            if (!userRepository.existsByUsername("admin")) {
                User adminUser = new User();
                adminUser.setUsername("admin");
                // adminUser.setPassword(passwordEncoder.encode("123456"));
                adminUser.setPassword("$2a$10$92IXUNpkjO0rOaenRkfhO.n2VX1L8/tOQoqCK1PnEQiZTVjz.ZIxS"); // 123456的BCrypt哈希
                adminUser.setRealName("系统管理员");
                adminUser.setEmail("admin@example.com");
                adminUser.setPhone("13800138000");
                adminUser.setStatus(User.UserStatus.ENABLED);
                adminUser.setRole(User.UserRole.SUPER_ADMIN);
                
                userRepository.save(adminUser);
                log.info("默认超级管理员账户已创建: admin/123456");
            }
            
            // 检查是否已存在普通管理员
            if (!userRepository.existsByUsername("manager")) {
                User managerUser = new User();
                managerUser.setUsername("manager");
                // managerUser.setPassword(passwordEncoder.encode("manager123"));
                managerUser.setPassword("$2a$10$92IXUNpkjO0rOaenRkfhO.n2VX1L8/tOQoqCK1PnEQiZTVjz.ZIxS"); // 123456的BCrypt哈希
                managerUser.setRealName("普通管理员");
                managerUser.setEmail("manager@example.com");
                managerUser.setPhone("13800138001");
                managerUser.setStatus(User.UserStatus.ENABLED);
                managerUser.setRole(User.UserRole.ADMIN);
                
                userRepository.save(managerUser);
                log.info("默认管理员账户已创建: manager/123456");
            }
            
            log.info("数据初始化完成");
        } catch (Exception e) {
            log.error("数据初始化失败: {}", e.getMessage());
            // 不抛出异常，让应用继续启动
        }
    }
}
