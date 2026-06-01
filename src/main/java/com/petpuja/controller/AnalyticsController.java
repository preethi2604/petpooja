package com.petpuja.controller;

import com.petpuja.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/analytics")
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    @GetMapping("/sales")
    public String salesAnalytics() {

        return analyticsService.getSalesAnalytics();
    }

    @GetMapping("/revenue")
    public String revenueReport() {

        return analyticsService.getRevenueReport();
    }
}