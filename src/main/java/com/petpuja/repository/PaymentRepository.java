package com.petpuja.repository;

import com.petpuja.model.Payment;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository
        extends JpaRepository<Payment, Long> {

    List<Payment> findByPaymentStatus(
            String paymentStatus);

    Payment findByOrderId(
            Long orderId);
}