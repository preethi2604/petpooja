package com.petpuja.repository;

import com.petpuja.model.Menu;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuRepository
        extends JpaRepository<Menu, Long> {

    // SEARCH MENU BY NAME
    List<Menu> findByItemNameContainingIgnoreCase(
            String itemName);
}