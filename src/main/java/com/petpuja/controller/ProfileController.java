package com.petpuja.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/profile")
public class ProfileController {

    @GetMapping("/{id}")
    public String getProfile(@PathVariable Long id) {

        return "Profile Details : " + id;
    }
}