package com.petpuja.controller;

import com.petpuja.model.Inventory;
import com.petpuja.service.InventoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService
            inventoryService;

    // =========================
    // ADD INVENTORY
    // =========================
    @PostMapping
    public Inventory addInventory(
            @RequestBody
            Inventory inventory) {

        return inventoryService
                .addInventory(inventory);
    }

    // =========================
    // GET ALL INVENTORY
    // =========================
    @GetMapping
    public List<Inventory>
    getAllInventory() {

        return inventoryService
                .getAllInventory();
    }

    // =========================
    // GET BY ID
    // =========================
    @GetMapping("/{id}")
    public Inventory getInventoryById(
            @PathVariable Long id) {

        return inventoryService
                .getInventoryById(id);
    }

    // =========================
    // CATEGORY BASED
    // =========================
    @GetMapping("/category/{category}")
    public List<Inventory>
    getByCategory(
            @PathVariable
            String category) {

        return inventoryService
                .getByCategory(category);
    }

    // =========================
    // STOCK STATUS
    // =========================
    @GetMapping("/status/{status}")
    public List<Inventory>
    getByStockStatus(
            @PathVariable
            String status) {

        return inventoryService
                .getByStockStatus(status);
    }

    // =========================
    // SEARCH INVENTORY
    // =========================
    @GetMapping("/search")
    public List<Inventory>
    searchInventory(
            @RequestParam
            String itemName) {

        return inventoryService
                .searchInventory(itemName);
    }

    // =========================
    // UPDATE INVENTORY
    // =========================
    @PutMapping("/{id}")
    public Inventory updateInventory(
            @PathVariable Long id,

            @RequestBody
            Inventory inventory) {

        return inventoryService
                .updateInventory(
                        id,
                        inventory);
    }

    // =========================
    // DELETE INVENTORY
    // =========================
    @DeleteMapping("/{id}")
    public String deleteInventory(
            @PathVariable Long id) {

        return inventoryService
                .deleteInventory(id);
    }
}