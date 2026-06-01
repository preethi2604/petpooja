package com.petpuja.service;

import com.petpuja.model.OrderItem;
import com.petpuja.repository.OrderItemRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    // =========================
    // ADD ORDER ITEM
    // =========================
    public OrderItem addOrderItem(
            OrderItem orderItem) {

        // AUTO TOTAL PRICE
        orderItem.setTotalPrice(
                orderItem.getPrice()
                * orderItem.getQuantity()
        );

        return orderItemRepository
                .save(orderItem);
    }

    // =========================
    // GET ALL ORDER ITEMS
    // =========================
    public List<OrderItem> getAllOrderItems() {

        return orderItemRepository.findAll();
    }

    // =========================
    // GET ITEMS BY ORDER ID
    // =========================
    public List<OrderItem> getItemsByOrderId(
            Long orderId) {

        return orderItemRepository
                .findByOrderId(orderId);
    }

    // =========================
    // DELETE ORDER ITEM
    // =========================
    public String deleteOrderItem(
            Long orderItemId) {

        orderItemRepository
                .deleteById(orderItemId);

        return "Order Item Deleted Successfully";
    }
}