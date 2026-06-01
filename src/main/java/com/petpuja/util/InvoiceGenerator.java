package com.petpuja.util;

import com.petpuja.model.Invoice;

import org.springframework.stereotype.Component;

@Component
public class InvoiceGenerator {

    public String generateInvoice(
            Invoice invoice) {

        StringBuilder builder =
                new StringBuilder();

        builder.append(
                "\n================================\n");

        builder.append(
                "        PETPUJA INVOICE\n");

        builder.append(
                "================================\n");

        // INVOICE ID
        builder.append("Invoice ID : ")
                .append(invoice.getInvoiceId())
                .append("\n");

        // ORDER ID
        builder.append("Order ID : ")
                .append(invoice.getOrderId())
                .append("\n");

        // TABLE ID
        builder.append("Table ID : ")
                .append(invoice.getTableId())
                .append("\n");

        // CUSTOMER NAME
        builder.append("Customer Name : ")
                .append(invoice.getCustomerName())
                .append("\n");

        // TOTAL AMOUNT
        builder.append("Total Amount : ₹")
                .append(invoice.getTotalAmount())
                .append("\n");

        // GST
        builder.append("GST Amount : ₹")
                .append(invoice.getGstAmount())
                .append("\n");

        // FINAL AMOUNT
        builder.append("Final Amount : ₹")
                .append(invoice.getFinalAmount())
                .append("\n");

        // PAYMENT METHOD
        builder.append("Payment Method : ")
                .append(invoice.getPaymentMethod())
                .append("\n");

        // PAYMENT STATUS
        builder.append("Payment Status : ")
                .append(invoice.getPaymentStatus())
                .append("\n");

        // INVOICE TIME
        builder.append("Invoice Time : ")
                .append(invoice.getInvoiceTime())
                .append("\n");

        builder.append(
                "================================\n");

        builder.append(
                "  THANK YOU VISIT AGAIN 😊\n");

        builder.append(
                "================================\n");

        return builder.toString();
    }
}