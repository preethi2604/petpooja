package com.petpuja.service;

import com.petpuja.model.KitchenQueue;
import com.petpuja.repository
        .KitchenQueueRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class KitchenQueueService {

    @Autowired
    private KitchenQueueRepository
            kitchenQueueRepository;

    // =========================
    // ADD TO KITCHEN QUEUE
    // =========================
    public KitchenQueue addToKitchenQueue(
            KitchenQueue kitchenQueue) {

        kitchenQueue.setAddedTime(
                LocalDateTime.now());

        return kitchenQueueRepository
                .save(kitchenQueue);
    }

    // =========================
    // GET ALL
    // =========================
    public List<KitchenQueue>
    getAllKitchenQueue() {

        return kitchenQueueRepository
                .findAll();
    }

    // =========================
    // GET BY STATUS
    // =========================
    public List<KitchenQueue>
    getByStatus(String status) {

        return kitchenQueueRepository
                .findByKitchenStatus(status);
    }

    // =========================
    // GET BY ORDER ID
    // =========================
    public List<KitchenQueue>
    getByOrderId(Long orderId) {

        return kitchenQueueRepository
                .findByOrderId(orderId);
    }

    // =========================
    // GET BY TABLE ID
    // =========================
    public List<KitchenQueue>
    getByTableId(Long tableId) {

        return kitchenQueueRepository
                .findByTableId(tableId);
    }

    // =========================
    // GET BY CHEF NAME
    // =========================
    public List<KitchenQueue>
    getByChefName(String chefName) {

        return kitchenQueueRepository
                .findByChefName(chefName);
    }

    // =========================
    // UPDATE STATUS
    // =========================
    public KitchenQueue updateKitchenStatus(
            Long kitchenQueueId,
            String status) {

        KitchenQueue kitchenQueue =
                kitchenQueueRepository
                        .findById(kitchenQueueId)
                        .orElse(null);

        if(kitchenQueue != null) {

            kitchenQueue.setKitchenStatus(
                    status);

            return kitchenQueueRepository
                    .save(kitchenQueue);
        }

        return null;
    }
}