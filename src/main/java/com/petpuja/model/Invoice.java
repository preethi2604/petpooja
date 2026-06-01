package com.petpuja.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "invoice")
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long invoiceId;

    // ORDER ID
    private Long orderId;

    // TABLE ID
    private Long tableId;

    // CUSTOMER NAME
    private String customerName;

    // TOTAL AMOUNT
    private Double totalAmount;

    // GST AMOUNT
    private Double gstAmount;

    // FINAL AMOUNT
    private Double finalAmount;

    // PAYMENT STATUS
    private String paymentStatus;

    // PAYMENT METHOD
    private String paymentMethod;

    // GENERATED TIME
    @JsonFormat(
            pattern =
            "dd-MM-yyyy hh:mm a")
    private LocalDateTime invoiceTime;

    // =========================
    // GETTERS AND SETTERS
    // =========================

    public Long getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(
            Long invoiceId) {

        this.invoiceId =
                invoiceId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getTableId() {
        return tableId;
    }

    public void setTableId(Long tableId) {
        this.tableId = tableId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(
            String customerName) {

        this.customerName =
                customerName;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(
            Double totalAmount) {

        this.totalAmount =
                totalAmount;
    }

    public Double getGstAmount() {
        return gstAmount;
    }

    public void setGstAmount(
            Double gstAmount) {

        this.gstAmount =
                gstAmount;
    }

    public Double getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(
            Double finalAmount) {

        this.finalAmount =
                finalAmount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(
            String paymentStatus) {

        this.paymentStatus =
                paymentStatus;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(
            String paymentMethod) {

        this.paymentMethod =
                paymentMethod;
    }

    public LocalDateTime getInvoiceTime() {
        return invoiceTime;
    }

    public void setInvoiceTime(
            LocalDateTime invoiceTime) {

        this.invoiceTime =
                invoiceTime;
    }
}