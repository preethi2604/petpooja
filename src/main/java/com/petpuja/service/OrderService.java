package com.petpuja.service;

import com.petpuja.dto.OrderItemDTO;
import com.petpuja.dto.OrderRequestDTO;

import com.petpuja.model.Order;
import com.petpuja.model.OrderItem;
import com.petpuja.model.OrderStatus;

import com.petpuja.repository.OrderItemRepository;
import com.petpuja.repository.OrderRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    // =========================
    // PLACE COMPLETE ORDER
    // =========================
    public Order placeOrder(
            OrderRequestDTO requestDTO) {

        // TOTAL AMOUNT
        double totalAmount = 0;

        // TODAY DATE
        LocalDate today =
                LocalDate.now();

        // TODAY ORDERS
        List<Order> todayOrders =
                orderRepository
                        .findByOrderDate(today);

        // DAILY ORDER NUMBER
        int dailyOrderNumber =
                todayOrders.size() + 1;

        // CREATE ORDER
        Order order = new Order();

        order.setTableId(
                requestDTO.getTableId());

        order.setOrderDate(today);

        order.setDailyOrderNumber(
                dailyOrderNumber);

        order.setOrderTime(
                LocalDateTime.now());

        // PAYMENT NOT DONE
        order.setPaymentDone(false);

        // ORDER STATUS
        order.setStatus(
                OrderStatus.PENDING);

        // SAVE TEMP ORDER
        Order savedOrder =
                orderRepository.save(order);

        // SAVE ORDER ITEMS
        for(OrderItemDTO itemDTO
                : requestDTO.getItems()) {

            OrderItem item =
                    new OrderItem();

            item.setOrderId(
                    savedOrder.getOrderId());

            item.setItemName(
                    itemDTO.getItemName());

            item.setQuantity(
                    itemDTO.getQuantity());

            item.setPrice(
                    itemDTO.getPrice());

            // ITEM TOTAL
            double itemTotal =
                    itemDTO.getPrice()
                            * itemDTO.getQuantity();

            item.setTotalPrice(
                    itemTotal);

            // ADD TOTAL
            totalAmount += itemTotal;

            // SAVE ITEM
            orderItemRepository.save(item);
        }

        // FINAL TOTAL
        savedOrder.setTotalAmount(
                totalAmount);

        // SAVE FINAL ORDER
        return orderRepository
                .save(savedOrder);
    }

    // =========================
    // GET ALL ORDERS
    // =========================
    public List<Order> getAllOrders() {

        return orderRepository.findAll();
    }

    // =========================
    // GET ORDER BY ID
    // =========================
    public Order getOrderById(Long id) {

        return orderRepository
                .findById(id)
                .orElse(null);
    }

    // =========================
    // UPDATE ORDER STATUS
    // =========================
    public Order updateOrderStatus(
            Long orderId,
            OrderStatus status) {

        Order order =
                orderRepository
                        .findById(orderId)
                        .orElse(null);

        if(order != null) {

            order.setStatus(status);

            return orderRepository
                    .save(order);
        }

        return null;
    }

    // =========================
    // GET ORDERS BY TABLE ID
    // =========================
    public List<Order> getOrdersByTableId(
            Long tableId) {

        return orderRepository
                .findByTableId(tableId);
    }

    // =========================
    // GET ORDERS BY STATUS
    // =========================
    public List<Order> getOrdersByStatus(
            OrderStatus status) {

        return orderRepository
                .findByStatus(status);
    }

    // =========================
    // CANCEL ORDER
    // =========================
    public Order cancelOrder(
            Long orderId) {

        Order order =
                orderRepository
                        .findById(orderId)
                        .orElse(null);

        if(order != null) {

            order.setStatus(
                    OrderStatus.CANCELLED);

            return orderRepository
                    .save(order);
        }

        return null;
    }
}