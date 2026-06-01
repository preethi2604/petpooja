package com.petpuja.repository;

import com.petpuja.model.Inventory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventoryRepository
        extends JpaRepository<Inventory, Long> {

    // CATEGORY BASED
    List<Inventory>
    findByCategory(String category);

    // STOCK STATUS
    List<Inventory>
    findByStockStatus(
            String stockStatus);

    // ITEM NAME SEARCH
    List<Inventory>
    findByItemNameContainingIgnoreCase(
            String itemName);
}