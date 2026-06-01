package com.petpuja.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/auth")
public class AdminAuthController {

    @PostMapping("/login")
    public String adminLogin() {

        return "Admin Login Successful";
    }
}