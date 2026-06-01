package com.petpuja.service;

import com.petpuja.model.DailyRevenue;
import com.petpuja.model.Order;
import com.petpuja.model.OrderStatus;
import com.petpuja.model.Payment;

import com.petpuja.repository.DailyRevenueRepository;
import com.petpuja.repository.OrderRepository;
import com.petpuja.repository.PaymentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private DailyRevenueRepository
            dailyRevenueRepository;

    // =========================
    // MAKE PAYMENT
    // =========================
    public Payment makePayment(
            Payment payment) {

        // PAYMENT SUCCESS
        payment.setPaymentStatus(
                "SUCCESS");

        // SAVE PAYMENT
        Payment savedPayment =
                paymentRepository
                        .save(payment);

        // =========================
        // UPDATE ORDER
        // =========================

        Order order =
                orderRepository
                        .findById(
                                payment.getOrderId())
                        .orElse(null);

        if(order != null) {

            // PAYMENT DONE
            order.setPaymentDone(true);

            // ORDER ACCEPTED
            order.setStatus(
                    OrderStatus.ACCEPTED);

            orderRepository.save(order);

            // =========================
            // DAILY REVENUE
            // =========================

            LocalDate today =
                    LocalDate.now();

            DailyRevenue revenue =
                    dailyRevenueRepository
                            .findByRevenueDate(
                                    today);

            if(revenue == null) {

                revenue =
                        new DailyRevenue();

                revenue.setRevenueDate(
                        today);

                revenue.setTotalOrders(1);

                revenue.setTotalRevenue(
                        payment.getAmount());
            }
            else {

                revenue.setTotalOrders(
                        revenue.getTotalOrders()
                                + 1);

                revenue.setTotalRevenue(
                        revenue.getTotalRevenue()
                                + payment.getAmount());
            }

            dailyRevenueRepository
                    .save(revenue);
        }

        return savedPayment;
    }
}