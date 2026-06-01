package com.petpuja.repository;

import com.petpuja.model.Invoice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvoiceRepository
        extends JpaRepository<Invoice, Long> {

    // GET BY ORDER ID
    List<Invoice>
    findByOrderId(Long orderId);

    // GET BY TABLE ID
    List<Invoice>
    findByTableId(Long tableId);

    // GET BY PAYMENT STATUS
    List<Invoice>
    findByPaymentStatus(
            String paymentStatus);
}