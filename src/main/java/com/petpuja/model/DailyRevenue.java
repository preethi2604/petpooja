package com.petpuja.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "daily_revenue")
public class DailyRevenue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate revenueDate;

    private Integer totalOrders;

    private Double totalRevenue;

    // GETTERS AND SETTERS

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getRevenueDate() {
        return revenueDate;
    }

    public void setRevenueDate(
            LocalDate revenueDate) {

        this.revenueDate = revenueDate;
    }

    public Integer getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(
            Integer totalOrders) {

        this.totalOrders = totalOrders;
    }

    public Double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(
            Double totalRevenue) {

        this.totalRevenue = totalRevenue;
    }
}