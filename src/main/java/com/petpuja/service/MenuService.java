package com.petpuja.service;

import com.petpuja.model.Menu;
import com.petpuja.dto.MenuDTO;
import com.petpuja.repository.MenuRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;

@Service
public class MenuService {

    @Autowired
    private MenuRepository menuRepository;

    // =========================
    // ADD MENU
    // =========================
    public Menu addMenu(Menu menu) {

        return menuRepository.save(menu);
    }

    // =========================
    // GET ALL MENU
    // =========================
    public List<Menu> getAllMenus() {

        return menuRepository.findAll();
    }

    // =========================
    // GET MENU BY ID
    // =========================
    public Menu getMenuById(Long id) {

        return menuRepository.findById(id)
                .orElse(null);
    }

    // =========================
    // SEARCH MENU BY NAME
    // =========================
    public List<Menu> searchMenuByName(
            String itemName) {

        return menuRepository
                .findByItemNameContainingIgnoreCase(
                        itemName
                );
    }

    // =========================
    // UPDATE MENU
    // =========================
    public Menu updateMenu(Long id,
                           Menu updatedMenu) {

        Menu existingMenu =
                menuRepository.findById(id)
                        .orElse(null);

        if(existingMenu != null) {

            existingMenu.setItemName(
                    updatedMenu.getItemName());

            existingMenu.setDescription(
                    updatedMenu.getDescription());

            existingMenu.setPrice(
                    updatedMenu.getPrice());

            // CATEGORY UPDATE
            existingMenu.setCategoryName(
                    updatedMenu.getCategoryName());

            return menuRepository.save(existingMenu);
        }

        return null;
    }

    // =========================
    // DELETE MENU
    // =========================
    public String deleteMenu(Long id) {

        menuRepository.deleteById(id);

        return "Menu Deleted Successfully";
    }

    // =========================
    // QR MENU RESPONSE
    // HIDE IDS
    // =========================
    public List<MenuDTO> getMenuDTOList() {

        // GET ALL MENUS
        List<Menu> menus =
                menuRepository.findAll();

        // DTO LIST
        List<MenuDTO> menuDTOList =
                new ArrayList<>();

        // LOOP
        for(Menu menu : menus) {

            MenuDTO dto = new MenuDTO();

            dto.setItemName(
                    menu.getItemName());

            dto.setDescription(
                    menu.getDescription());

            dto.setPrice(
                    menu.getPrice());

            // CATEGORY NAME
            dto.setCategoryName(
                    menu.getCategoryName());

            menuDTOList.add(dto);
        }

        return menuDTOList;
    }
}