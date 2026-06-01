package com.petpuja.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/razorpay")
public class RazorpayController {

    @PostMapping("/create-order")
    public String createOrder() {

        return "Razorpay Order Created Successfully";
    }
}