package com.example.cursordemo1.controller;

import com.example.cursordemo1.dto.ApiResponse;
import com.example.cursordemo1.dto.UserUpdateDto;
import com.example.cursordemo1.entity.User;
import com.example.cursordemo1.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UserController {
    
    private final UserService userService;
    
    @GetMapping
    // @PreAuthorize("hasRole('ADMIN') or hasRole('SUPER_ADMIN')")
    public ResponseEntity<ApiResponse<Page<User>>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String realName,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) User.UserStatus status,
            @RequestParam(required = false) User.UserRole role) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<User> users = userService.findAllUsers(username, realName, email, status, role, pageable);
        
        return ResponseEntity.ok(ApiResponse.success("查询成功", users));
    }
    
    @GetMapping("/{id}")
    // @PreAuthorize("hasRole('ADMIN') or hasRole('SUPER_ADMIN') or #id == authentication.principal.id")
    public ResponseEntity<ApiResponse<User>> getUserById(@PathVariable Long id) {
        try {
            User user = userService.findById(id);
            return ResponseEntity.ok(ApiResponse.success("查询成功", user));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @PutMapping("/{id}")
    // @PreAuthorize("hasRole('ADMIN') or hasRole('SUPER_ADMIN') or #id == authentication.principal.id")
    public ResponseEntity<ApiResponse<User>> updateUser(@PathVariable Long id, 
                                                      @Valid @RequestBody UserUpdateDto updateDto) {
        try {
            User updatedUser = userService.updateUser(id, updateDto);
            return ResponseEntity.ok(ApiResponse.success("更新成功", updatedUser));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @DeleteMapping("/{id}")
    // @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<ApiResponse<String>> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.ok(ApiResponse.success("删除成功", "用户已删除"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @PutMapping("/{id}/status")
    // @PreAuthorize("hasRole('ADMIN') or hasRole('SUPER_ADMIN')")
    public ResponseEntity<ApiResponse<String>> updateUserStatus(@PathVariable Long id,
                                                              @RequestBody java.util.Map<String, String> statusUpdate) {
        try {
            String statusStr = statusUpdate.get("status");
            User.UserStatus status = User.UserStatus.valueOf(statusStr);
            userService.updateUserStatus(id, status);
            return ResponseEntity.ok(ApiResponse.success("状态更新成功", "用户状态已更新"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @PostMapping
    // @PreAuthorize("hasRole('ADMIN') or hasRole('SUPER_ADMIN')")
    public ResponseEntity<ApiResponse<User>> createUser(@Valid @RequestBody UserUpdateDto userDto) {
        try {
            User createdUser = userService.createUser(userDto);
            return ResponseEntity.ok(ApiResponse.success("创建用户成功", createdUser));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<User>> registerUser(@Valid @RequestBody UserUpdateDto registrationDto) {
        // 这里可以添加额外的注册逻辑
        return ResponseEntity.ok(ApiResponse.success("注册接口", null));
    }
}
