package com.etc.controller;

import com.etc.dto.LoginRequest;
import com.etc.dto.RegisterRequest;
import com.etc.dto.UserDTO;
import com.etc.service.UserService;
import com.etc.util.ResponseUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        try {
            UserDTO user = userService.register(request);
            return ResponseUtil.success("注册成功", user);
        } catch (Exception e) {
            log.error("注册失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        try {
            String token = userService.login(request);
            return ResponseUtil.success("登录成功", token);
        } catch (Exception e) {
            log.error("登录失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        try {
            var user = userService.getUserById(id);
            return ResponseUtil.success("查询成功", user);
        } catch (Exception e) {
            log.error("查询用户失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }
}
