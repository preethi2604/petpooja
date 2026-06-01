package com.petpuja.model;

import jakarta.persistence.*;

@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long inventoryId;

    // ITEM NAME
    private String itemName;

    // CATEGORY
    private String category;

    // AVAILABLE STOCK
    private Integer availableStock;

    // UNIT
    // KG / LITERS / PIECES
    private String unit;

    // MINIMUM STOCK ALERT
    private Integer minimumStock;

    // PRICE
    private Double price;

    // STOCK STATUS
    // IN_STOCK / LOW_STOCK / OUT_OF_STOCK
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