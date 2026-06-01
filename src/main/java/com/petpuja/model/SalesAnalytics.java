package com.petpuja.model;

import jakarta.persistence.*;

@Entity
public class SalesAnalytics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long analyticsId;

    private String topSellingItem;

    private Integer totalSold;

    private Double totalRevenue;

    public Long getAnalyticsId() {
        return analyticsId;
    }

    public void setAnalyticsId(Long analyticsId) {
        this.analyticsId = analyticsId;
    }

    public String getTopSellingItem() {
        return topSellingItem;
    }

    public void setTopSellingItem(String topSellingItem) {
        this.topSellingItem = topSellingItem;
    }

    public Integer getTotalSold() {
        return totalSold;
    }

    public void setTotalSold(Integer totalSold) {
        this.totalSold = totalSold;
    }

    public Double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(Double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
}