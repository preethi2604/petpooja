package com.petpuja.controller;

import com.petpuja.dto.ForgotPasswordRequest;
import com.petpuja.model.User;
import com.petpuja.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody User user) {

        return authService.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password) {

        return authService.login(email, password);
    }
    // LOGOUT
    @PostMapping("/logout")
    public String logout() {

        return authService.logout();
    }

//    // FORGOT PASSWORD
@PostMapping("/forgot-password")
public String forgotPassword(@RequestParam String email,
                             @RequestParam String newPassword) {

    return authService.forgotPassword(email, newPassword);
}
}