package com.petpuja.controller;

import com.petpuja.model.Cart;
import com.petpuja.service.CartService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    // SAVE CART
    @PostMapping("/add")
    public Cart saveCart(@RequestBody Cart cart) {

        return cartService.saveCart(cart);
    }

    // GET CART BY USER ID
    @GetMapping("/{userId}")
    public Cart getCart(@PathVariable Long userId) {

        return cartService.getCartByUserId(userId);
    }
}