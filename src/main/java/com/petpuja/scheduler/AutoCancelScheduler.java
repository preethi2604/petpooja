package com.petpuja.scheduler;

import com.petpuja.model.Order;
import com.petpuja.model.OrderStatus;
import com.petpuja.repository.OrderRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class AutoCancelScheduler {

    @Autowired
    private OrderRepository orderRepository;

    // RUN EVERY 5 MINUTES
    @Scheduled(fixedRate = 300000)
    public void checkDelayedOrders() {

        // GET PENDING ORDERS
        List<Order> pendingOrders =
                orderRepository.findByStatus(
                        OrderStatus.PENDING
                );

        for(Order order : pendingOrders) {

            LocalDateTime orderTime =
                    order.getOrderTime();

            // CHECK IF ORDER IS OLDER THAN 30 MINUTES
            if(orderTime != null &&
                    orderTime.isBefore(
                            LocalDateTime.now()
                                    .minusMinutes(30)
                    )) {

                // CHANGE STATUS TO DELAYED
                order.setStatus(
                        OrderStatus.DELAYED
                );

                // SAVE UPDATED STATUS
                orderRepository.save(order);

                // RESTAURANT ALERT MESSAGE
                System.out.println(
                        "🚨 ALERT : Order Delayed | Order ID : "
                                + order.getOrderId()
                                + " | Table ID : "
                                + order.getTableId()
                );
            }
        }
    }
}