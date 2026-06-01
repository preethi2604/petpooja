package com.petpuja.controller;

import com.petpuja.model.Payment;
import com.petpuja.service.PaymentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // =========================
    // MAKE PAYMENT
    // =========================
    @PostMapping
    public Payment makePayment(
            @RequestBody Payment payment) {

        return paymentService
                .makePayment(payment);
    }
}