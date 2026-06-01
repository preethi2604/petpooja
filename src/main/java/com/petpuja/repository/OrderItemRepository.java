package com.petpuja.repository;

import com.petpuja.model.OrderItem;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepository
        extends JpaRepository<OrderItem, Long> {

    // GET ITEMS BY ORDER ID
    List<OrderItem> findByOrderId(
            Long orderId);

    // TOP SELLING ITEMS
    @Query(
        "SELECT o.itemName, SUM(o.quantity) " +
        "FROM OrderItem o " +
        "GROUP BY o.itemName " +
        "ORDER BY SUM(o.quantity) DESC"
    )
    List<Object[]> getTopSellingItems();
}