package com.petpuja.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/live/orders")
public class LiveOrderController {

    @GetMapping
    public String liveOrders() {

        return "Live Order Updates";
    }
}