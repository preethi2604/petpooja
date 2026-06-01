package com.petpuja.dto;

import java.time.LocalDateTime;

public class KitchenQueueDTO {

    private Long kitchenQueueId;

    private Long orderId;

    private Long tableId;

    private String itemName;

    private Integer quantity;

    private String kitchenStatus;

    private String chefName;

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