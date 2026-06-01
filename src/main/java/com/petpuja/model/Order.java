package com.petpuja.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    // DAILY ORDER NUMBER
    private Integer dailyOrderNumber;

    // ORDER DATE
    private LocalDate orderDate;

    // TABLE ID
    private Long tableId;

    // TOTAL AMOUNT
    private Double totalAmount;

    // PAYMENT STATUS
    private Boolean paymentDone = false;

    // ORDER STATUS
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    // ORDER TIME
    @JsonFormat(
            pattern =
            "dd-MM-yyyy hh:mm a")
    private LocalDateTime orderTime;

    // =========================
    // GETTERS AND SETTERS
    // =========================

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Integer getDailyOrderNumber() {
        return dailyOrderNumber;
    }

    public void setDailyOrderNumber(
            Integer dailyOrderNumber) {

        this.dailyOrderNumber =
                dailyOrderNumber;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(
            LocalDate orderDate) {

        this.orderDate = orderDate;
    }

    public Long getTableId() {
        return tableId;
    }

    public void setTableId(Long tableId) {
        this.tableId = tableId;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(
            Double totalAmount) {

        this.totalAmount = totalAmount;
    }

    public Boolean getPaymentDone() {
        return paymentDone;
    }

    public void setPaymentDone(
            Boolean paymentDone) {

        this.paymentDone = paymentDone;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(
            OrderStatus status) {

        this.status = status;
    }

    public LocalDateTime getOrderTime() {
        return orderTime;
    }

    public void setOrderTime(
            LocalDateTime orderTime) {

        this.orderTime = orderTime;
    }
}