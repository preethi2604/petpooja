package com.petpuja.controller;

import com.petpuja.model.Menu;
import com.petpuja.dto.MenuDTO;
import com.petpuja.service.MenuService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    private MenuService menuService;

    // ADD MENU
    @PostMapping("/add")
    public Menu addMenu(@RequestBody Menu menu) {

        return menuService.addMenu(menu);
    }

    // GET ALL MENUS
    @GetMapping("/all")
    public List<Menu> getMenus() {

        return menuService.getAllMenus();
    }

    // GET MENU BY ID
    @GetMapping("/{id}")
    public Menu getMenuById(@PathVariable Long id) {

        return menuService.getMenuById(id);
    }

    // UPDATE MENU
    @PutMapping("/update/{id}")
    public Menu updateMenu(@PathVariable Long id,
                           @RequestBody Menu menu) {

        return menuService.updateMenu(id, menu);
    }

    // OPEN MENU FROM QR SCAN
    

    @GetMapping("/table/{tableId}")
    public List<MenuDTO> openMenu(
            @PathVariable Long tableId) {

        return menuService.getMenuDTOList();
    }
    
    
    
    // SEARCH MENU
    @GetMapping("/search")
    public List<Menu> searchMenu(
            @RequestParam String itemName) {

        return menuService
                .searchMenuByName(itemName);
    }

    // DELETE MENU
    @DeleteMapping("/delete/{id}")
    public String deleteMenu(@PathVariable Long id) {

        return menuService.deleteMenu(id);
    }
}