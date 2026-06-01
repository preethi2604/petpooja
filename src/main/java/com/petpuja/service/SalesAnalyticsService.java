package com.petpuja.service;

import com.petpuja.repository
        .OrderItemRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalesAnalyticsService {

    @Autowired
    private OrderItemRepository
            orderItemRepository;

    // =========================
    // TOP SELLING ITEMS
    // =========================
    public List<Object[]>
    getTopSellingItems() {

        return orderItemRepository
                .getTopSellingItems();
    }
}