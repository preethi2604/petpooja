package com.petpuja.scheduler;

import com.petpuja.model.Order;
import com.petpuja.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DailyReportScheduler {

    @Autowired
    private OrderRepository orderRepository;

    // Runs Daily At 11:00 PM
    @Scheduled(cron = "0 0 23 * * ?")
    public void generateDailyReport() {

        List<Order> orders = orderRepository.findAll();

        double totalRevenue = 0;

        int totalOrders = orders.size();

        int completedOrders = 0;

        int cancelledOrders = 0;

        for (Order order : orders) {

            // Revenue
            if (order.getTotalAmount() != null) {

                totalRevenue += order.getTotalAmount();
            }

            // Status Count
            if ("COMPLETED".equals(order.getStatus())) {

                completedOrders++;
            }

            if ("CANCELLED".equals(order.getStatus())) {

                cancelledOrders++;
            }
        }

        System.out.println("\n========= DAILY REPORT =========");

        System.out.println("Date : "
                + LocalDate.now());

        System.out.println("Total Orders : "
                + totalOrders);

        System.out.println("Completed Orders : "
                + completedOrders);

        System.out.println("Cancelled Orders : "
                + cancelledOrders);

        System.out.println("Total Revenue : ₹"
                + totalRevenue);

        System.out.println("================================");
    }
}