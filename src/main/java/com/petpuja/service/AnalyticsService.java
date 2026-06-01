package com.petpuja.service;

import org.springframework.stereotype.Service;

@Service
public class AnalyticsService {

    public String getSalesAnalytics() {

        return "Sales Analytics Data";
    }

    public String getRevenueReport() {

        return "Revenue Report Generated";
    }
}