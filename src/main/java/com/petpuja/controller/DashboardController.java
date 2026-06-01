package com.petpuja.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/dashboard")
public class DashboardController {

    @GetMapping
    public String dashboard() {

        return "Admin Dashboard";
    }
}