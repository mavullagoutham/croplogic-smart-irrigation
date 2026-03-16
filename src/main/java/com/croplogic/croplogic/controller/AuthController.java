package com.croplogic.croplogic.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import com.croplogic.croplogic.model.User;
import com.croplogic.croplogic.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.register(user);
    }

    @PostMapping("/login")
    public boolean login(@RequestBody Map<String, String> loginData) {
        return userService.login(
                loginData.get("email"),
                loginData.get("password")
        );
    }
}