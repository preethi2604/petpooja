package com.petpuja.repository;

import com.petpuja.model.Order;
import com.petpuja.model.OrderStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface OrderRepository
        extends JpaRepository<Order, Long> {

    List<Order> findByStatus(
            OrderStatus status);

    List<Order> findByTableId(
            Long tableId);

    // TODAY ORDERS
    List<Order> findByOrderDate(
            LocalDate orderDate);
}