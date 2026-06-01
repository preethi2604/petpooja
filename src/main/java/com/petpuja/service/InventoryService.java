package com.petpuja.service;

import com.petpuja.model.Inventory;
import com.petpuja.repository
        .InventoryRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository
            inventoryRepository;

    // =========================
    // ADD INVENTORY
    // =========================
    public Inventory addInventory(
            Inventory inventory) {

        // STOCK STATUS
        if(inventory.getAvailableStock() <= 0) {

            inventory.setStockStatus(
                    "OUT_OF_STOCK");
        }
        else if(inventory.getAvailableStock()
                <= inventory.getMinimumStock()) {

            inventory.setStockStatus(
                    "LOW_STOCK");
        }
        else {

            inventory.setStockStatus(
                    "IN_STOCK");
        }

        return inventoryRepository
                .save(inventory);
    }

    // =========================
    // GET ALL INVENTORY
    // =========================
    public List<Inventory>
    getAllInventory() {

        return inventoryRepository
                .findAll();
    }

    // =========================
    // GET BY ID
    // =========================
    public Inventory getInventoryById(
            Long id) {

        return inventoryRepository
                .findById(id)
                .orElse(null);
    }

    // =========================
    // CATEGORY BASED
    // =========================
    public List<Inventory>
    getByCategory(
            String category) {

        return inventoryRepository
                .findByCategory(category);
    }

    // =========================
    // STOCK STATUS
    // =========================
    public List<Inventory>
    getByStockStatus(
            String status) {

        return inventoryRepository
                .findByStockStatus(status);
    }

    // =========================
    // SEARCH ITEM
    // =========================
    public List<Inventory>
    searchInventory(
            String itemName) {

        return inventoryRepository
                .findByItemNameContainingIgnoreCase(
                        itemName);
    }

    // =========================
    // UPDATE INVENTORY
    // =========================
    public Inventory updateInventory(
            Long id,
            Inventory updatedInventory) {

        Inventory inventory =
                inventoryRepository
                        .findById(id)
                        .orElse(null);

        if(inventory != null) {

            inventory.setItemName(
                    updatedInventory.getItemName());

            inventory.setCategory(
                    updatedInventory.getCategory());

            inventory.setAvailableStock(
                    updatedInventory.getAvailableStock());

            inventory.setUnit(
                    updatedInventory.getUnit());

            inventory.setMinimumStock(
                    updatedInventory.getMinimumStock());

            inventory.setPrice(
                    updatedInventory.getPrice());

            // UPDATE STATUS
            if(updatedInventory
                    .getAvailableStock() <= 0) {

                inventory.setStockStatus(
                        "OUT_OF_STOCK");
            }
            else if(updatedInventory
                    .getAvailableStock()
                    <= updatedInventory
                    .getMinimumStock()) {

                inventory.setStockStatus(
                        "LOW_STOCK");
            }
            else {

                inventory.setStockStatus(
                        "IN_STOCK");
            }

            return inventoryRepository
                    .save(inventory);
        }

        return null;
    }

    // =========================
    // DELETE INVENTORY
    // =========================
    public String deleteInventory(
            Long id) {

        inventoryRepository
                .deleteById(id);

        return "Inventory Deleted Successfully";
    }
}