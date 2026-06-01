package com.petpuja.repository;

import com.petpuja.model.KitchenQueue;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KitchenQueueRepository
        extends JpaRepository<KitchenQueue, Long> {

    // GET BY STATUS
    List<KitchenQueue>
    findByKitchenStatus(
            String kitchenStatus);

    // GET BY ORDER ID
    List<KitchenQueue>
    findByOrderId(Long orderId);

    // GET BY TABLE ID
    List<KitchenQueue>
    findByTableId(Long tableId);

    // GET BY CHEF
    List<KitchenQueue>
    findByChefName(String chefName);
}