package com.petpuja.controller;

import com.petpuja.dto.OrderRequestDTO;

import com.petpuja.model.Order;
import com.petpuja.model.OrderStatus;

import com.petpuja.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // =========================
    // PLACE COMPLETE ORDER
    // =========================
    @PostMapping
    public Order placeOrder(
            @RequestBody
            OrderRequestDTO requestDTO) {

        return orderService
                .placeOrder(requestDTO);
    }

    // =========================
    // GET ALL ORDERS
    // =========================
    @GetMapping
    public List<Order> getAllOrders() {

        return orderService.getAllOrders();
    }

    // =========================
    // GET ORDER BY ID
    // =========================
    @GetMapping("/{id}")
    public Order getOrderById(
            @PathVariable Long id) {

        return orderService
                .getOrderById(id);
    }

    // =========================
    // UPDATE ORDER STATUS
    // =========================
    @PutMapping("/{orderId}/status")
    public Order updateOrderStatus(
            @PathVariable Long orderId,

            @RequestParam
            OrderStatus status) {

        return orderService
                .updateOrderStatus(
                        orderId,
                        status
                );
    }

    // =========================
    // GET ORDERS BY TABLE ID
    // =========================
    @GetMapping("/table/{tableId}")
    public List<Order> getOrdersByTableId(
            @PathVariable Long tableId) {

        return orderService
                .getOrdersByTableId(tableId);
    }

    // =========================
    // GET ORDERS BY STATUS
    // =========================
    @GetMapping("/status/{status}")
    public List<Order> getOrdersByStatus(
            @PathVariable
            OrderStatus status) {

        return orderService
                .getOrdersByStatus(status);
    }

    // =========================
    // CANCEL ORDER
    // =========================
    @PutMapping("/{orderId}/cancel")
    public Order cancelOrder(
            @PathVariable Long orderId) {

        return orderService
                .cancelOrder(orderId);
    }
}