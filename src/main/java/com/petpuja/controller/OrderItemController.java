package com.petpuja.controller;

import com.petpuja.model.OrderItem;
import com.petpuja.service.OrderItemService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order-items")
public class OrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    // =========================
    // ADD ORDER ITEM
    // =========================
    @PostMapping
    public OrderItem addOrderItem(
            @RequestBody OrderItem orderItem) {

        return orderItemService
                .addOrderItem(orderItem);
    }

    // =========================
    // GET ALL ORDER ITEMS
    // =========================
    @GetMapping
    public List<OrderItem> getAllOrderItems() {

        return orderItemService
                .getAllOrderItems();
    }

    // =========================
    // GET ITEMS BY ORDER ID
    // =========================
    @GetMapping("/{orderId}")
    public List<OrderItem> getItemsByOrderId(
            @PathVariable Long orderId) {

        return orderItemService
                .getItemsByOrderId(orderId);
    }

    // =========================
    // DELETE ORDER ITEM
    // =========================
    @DeleteMapping("/{orderItemId}")
    public String deleteOrderItem(
            @PathVariable Long orderItemId) {

        return orderItemService
                .deleteOrderItem(orderItemId);
    }
}