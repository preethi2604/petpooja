package com.petpuja.dto;

import java.time.LocalDateTime;

public class InvoiceDTO {

    private Long invoiceId;

    private Long orderId;

    private Long tableId;

    private String customerName;

    private Double totalAmount;

    private Double gstAmount;

    private Double finalAmount;

    private String paymentStatus;

    private String paymentMethod;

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