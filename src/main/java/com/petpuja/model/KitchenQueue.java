package com.petpuja.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "kitchen_queue")
public class KitchenQueue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long kitchenQueueId;

    // ORDER ID
    private Long orderId;

    // TABLE ID
    private Long tableId;

    // FOOD ITEM
    private String itemName;

    // QUANTITY
    private Integer quantity;

    // STATUS
    // PENDING / PREPARING / READY
    private String kitchenStatus;

    // CHEF NAME
    private String chefName;

    // ADDED TIME
    @JsonFormat(
            pattern =
            "dd-MM-yyyy hh:mm a")
    private LocalDateTime addedTime;

    // =========================
    // GETTERS AND SETTERS
    // =========================

    public Long getKitchenQueueId() {
        return kitchenQueueId;
    }

    public void setKitchenQueueId(
            Long kitchenQueueId) {

        this.kitchenQueueId =
                kitchenQueueId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getTableId() {
        return tableId;
    }

    public void setTableId(Long tableId) {
        this.tableId = tableId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(
            String itemName) {

        this.itemName = itemName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(
            Integer quantity) {

        this.quantity = quantity;
    }

    public String getKitchenStatus() {
        return kitchenStatus;
    }

    public void setKitchenStatus(
            String kitchenStatus) {

        this.kitchenStatus =
                kitchenStatus;
    }

    public String getChefName() {
        return chefName;
    }

    public void setChefName(
            String chefName) {

        this.chefName = chefName;
    }

    public LocalDateTime getAddedTime() {
        return addedTime;
    }

    public void setAddedTime(
            LocalDateTime addedTime) {

        this.addedTime = addedTime;
    }
}