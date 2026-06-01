package com.petpuja.service;

import com.petpuja.model.Invoice;
import com.petpuja.repository
        .InvoiceRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepository
            invoiceRepository;

    // =========================
    // GENERATE INVOICE
    // =========================
    public Invoice generateInvoice(
            Invoice invoice) {

        // GST CALCULATION
        Double gstAmount =
                invoice.getTotalAmount()
                        * 0.05;

        // FINAL AMOUNT
        Double finalAmount =
                invoice.getTotalAmount()
                        + gstAmount;

        invoice.setGstAmount(
                gstAmount);

        invoice.setFinalAmount(
                finalAmount);

        invoice.setInvoiceTime(
                LocalDateTime.now());

        return invoiceRepository
                .save(invoice);
    }

    // =========================
    // GET ALL INVOICES
    // =========================
    public List<Invoice>
    getAllInvoices() {

        return invoiceRepository
                .findAll();
    }

    // =========================
    // GET BY ORDER ID
    // =========================
    public List<Invoice>
    getByOrderId(Long orderId) {

        return invoiceRepository
                .findByOrderId(orderId);
    }

    // =========================
    // GET BY TABLE ID
    // =========================
    public List<Invoice>
    getByTableId(Long tableId) {

        return invoiceRepository
                .findByTableId(tableId);
    }

    // =========================
    // GET BY PAYMENT STATUS
    // =========================
    public List<Invoice>
    getByPaymentStatus(
            String paymentStatus) {

        return invoiceRepository
                .findByPaymentStatus(
                        paymentStatus);
    }
}