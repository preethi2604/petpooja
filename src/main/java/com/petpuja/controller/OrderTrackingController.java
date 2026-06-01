package com.petpuja.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders/tracking")
public class OrderTrackingController {

    @GetMapping("/{orderId}")
    public String trackOrder(@PathVariable Long orderId) {

        return "Tracking Order : " + orderId;
    }
}