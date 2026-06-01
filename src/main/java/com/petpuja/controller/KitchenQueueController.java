package com.petpuja.controller;

import com.petpuja.model.KitchenQueue;
import com.petpuja.service
        .KitchenQueueService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/kitchen")
public class KitchenQueueController {

    @Autowired
    private KitchenQueueService
            kitchenQueueService;

    // =========================
    // ADD TO KITCHEN QUEUE
    // =========================
    @PostMapping
    public KitchenQueue addToKitchenQueue(
            @RequestBody
            KitchenQueue kitchenQueue) {

        return kitchenQueueService
                .addToKitchenQueue(
                        kitchenQueue);
    }

    // =========================
    // GET ALL KITCHEN QUEUE
    // =========================
    @GetMapping
    public List<KitchenQueue>
    getAllKitchenQueue() {

        return kitchenQueueService
                .getAllKitchenQueue();
    }

    // =========================
    // GET BY STATUS
    // =========================
    @GetMapping("/status/{status}")
    public List<KitchenQueue>
    getByStatus(
            @PathVariable
            String status) {

        return kitchenQueueService
                .getByStatus(status);
    }

    // =========================
    // GET BY ORDER ID
    // =========================
    @GetMapping("/order/{orderId}")
    public List<KitchenQueue>
    getByOrderId(
            @PathVariable
            Long orderId) {

        return kitchenQueueService
                .getByOrderId(orderId);
    }

    // =========================
    // GET BY TABLE ID
    // =========================
    @GetMapping("/table/{tableId}")
    public List<KitchenQueue>
    getByTableId(
            @PathVariable
            Long tableId) {

        return kitchenQueueService
                .getByTableId(tableId);
    }

    // =========================
    // GET BY CHEF NAME
    // =========================
    @GetMapping("/chef/{chefName}")
    public List<KitchenQueue>
    getByChefName(
            @PathVariable
            String chefName) {

        return kitchenQueueService
                .getByChefName(chefName);
    }

    // =========================
    // UPDATE KITCHEN STATUS
    // =========================
    @PutMapping("/{kitchenQueueId}/status")
    public KitchenQueue updateKitchenStatus(
            @PathVariable
            Long kitchenQueueId,

            @RequestParam
            String status) {

        return kitchenQueueService
                .updateKitchenStatus(
                        kitchenQueueId,
                        status);
    }
}