package com.petpuja.dto;

public class SalesAnalyticsDTO {

    private String topSellingItem;

    private Integer totalSold;

    private Double totalRevenue;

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