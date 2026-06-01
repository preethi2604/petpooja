package com.petpuja.controller;

import com.petpuja.service
        .SalesAnalyticsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/analytics")
public class SalesAnalyticsController {

    @Autowired
    private SalesAnalyticsService
            salesAnalyticsService;

    // =========================
    // TOP SELLING ITEMS
    // =========================
    @GetMapping("/top-selling")
    public List<Object[]>
    getTopSellingItems() {

        return salesAnalyticsService
                .getTopSellingItems();
    }
}