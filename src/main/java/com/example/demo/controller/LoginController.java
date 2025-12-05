package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class LoginController {
    record User(String username, String password) {}
    
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody User user) {
        boolean success = "admin".equals(user.username) && "654321".equals(user.password);
        return Map.of("success", success, "message", success ? "登录成功" : "用户名或密码错误");
    }
}
@PostMapping("/forgot") public String forgot() { return "请联系管理员"; }
// TODO: 下次用 CSS 改
