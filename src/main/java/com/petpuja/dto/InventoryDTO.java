package com.petpuja.dto;

public class InventoryDTO {

    private Long inventoryId;

    private String itemName;

    private String category;

    private Integer availableStock;

    private String unit;

    private Integer minimumStock;

    private Double price;

    private String stockStatus;

    // =========================
    // GETTERS AND SETTERS
    // =========================

    public Long getInventoryId() {
        return inventoryId;
    }

    public void setInventoryId(
            Long inventoryId) {

        this.inventoryId =
                inventoryId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(
            String itemName) {

        this.itemName =
                itemName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(
            String category) {

        this.category =
                category;
    }

    public Integer getAvailableStock() {
        return availableStock;
    }

    public void setAvailableStock(
            Integer availableStock) {

        this.availableStock =
                availableStock;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(
            String unit) {

        this.unit = unit;
    }

    public Integer getMinimumStock() {
        return minimumStock;
    }

    public void setMinimumStock(
            Integer minimumStock) {

        this.minimumStock =
                minimumStock;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(
            Double price) {

        this.price = price;
    }

    public String getStockStatus() {
        return stockStatus;
    }

    public void setStockStatus(
            String stockStatus) {

        this.stockStatus =
                stockStatus;
    }
}