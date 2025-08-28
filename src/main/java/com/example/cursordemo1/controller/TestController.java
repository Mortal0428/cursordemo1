package com.example.cursordemo1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import com.example.cursordemo1.dto.UserRegistrationDto;

@RestController
@RequestMapping("/test")
public class TestController {
    
    @Autowired
    private DataSource dataSource;
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    @GetMapping("/hello")
    public String hello() {
        return "Hello, 后台管理系统启动成功！";
    }
    
    @GetMapping("/db-test")
    public Map<String, Object> testDatabase() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 测试数据库连接
            Connection connection = dataSource.getConnection();
            result.put("databaseConnected", true);
            result.put("databaseUrl", connection.getMetaData().getURL());
            result.put("databaseProductName", connection.getMetaData().getDatabaseProductName());
            result.put("databaseVersion", connection.getMetaData().getDatabaseProductVersion());
            connection.close();
            
            // 测试简单查询
            try {
                String tableCount = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM information_schema.tables WHERE table_schema = 'admin_system'", String.class);
                result.put("tableCount", tableCount);
                result.put("queryTest", true);
            } catch (Exception e) {
                result.put("queryTest", false);
                result.put("queryError", e.getMessage());
            }
            
        } catch (SQLException e) {
            result.put("databaseConnected", false);
            result.put("databaseError", e.getMessage());
        }
        
        return result;
    }
    
    @GetMapping("/api-test")
    public Map<String, Object> testApi() {
        Map<String, Object> result = new HashMap<>();
        result.put("message", "API测试成功");
        result.put("timestamp", System.currentTimeMillis());
        result.put("status", "OK");
        return result;
    }
    
    @GetMapping("/test-register")
    public Map<String, Object> testUserRegistration() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            result.put("message", "测试开始");
            
            // 测试数据库表结构
            try {
                String userTableInfo = jdbcTemplate.queryForObject(
                    "SELECT COUNT(*) FROM user", String.class);
                result.put("userTableExists", true);
                result.put("userTableCount", userTableInfo);
            } catch (Exception e) {
                result.put("userTableExists", false);
                result.put("userTableError", e.getMessage());
            }
            
            result.put("status", "success");
            
        } catch (Exception e) {
            result.put("error", e.getMessage());
            result.put("status", "error");
        }
        
        return result;
    }
}
