package com.petpuja.controller;

import com.petpuja.model.Invoice;
import com.petpuja.service.InvoiceService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/invoice")
public class InvoiceController {

    @Autowired
    private InvoiceService
            invoiceService;

    // =========================
    // GENERATE INVOICE
    // =========================
    @PostMapping
    public Invoice generateInvoice(
            @RequestBody
            Invoice invoice) {

        return invoiceService
                .generateInvoice(invoice);
    }

    // =========================
    // GET ALL INVOICES
    // =========================
    @GetMapping
    public List<Invoice>
    getAllInvoices() {

        return invoiceService
                .getAllInvoices();
    }

    // =========================
    // GET BY ORDER ID
    // =========================
    @GetMapping("/order/{orderId}")
    public List<Invoice>
    getByOrderId(
            @PathVariable
            Long orderId) {

        return invoiceService
                .getByOrderId(orderId);
    }

    // =========================
    // GET BY TABLE ID
    // =========================
    @GetMapping("/table/{tableId}")
    public List<Invoice>
    getByTableId(
            @PathVariable
            Long tableId) {

        return invoiceService
                .getByTableId(tableId);
    }

    // =========================
    // GET BY PAYMENT STATUS
    // =========================
    @GetMapping("/payment-status/{status}")
    public List<Invoice>
    getByPaymentStatus(
            @PathVariable
            String status) {

        return invoiceService
                .getByPaymentStatus(status);
    }
}