package com.example.vinylstore.controller;

import com.example.vinylstore.model.Cart;
import com.example.vinylstore.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    // Create new cart
    @PostMapping("/create")
    public Cart createCart() {
        return cartService.createCart();
    }

    // Get cart by ID
    @GetMapping("/{cartId}")
    public Cart getCart(@PathVariable Long cartId) {
        return cartService.getCartById(cartId);
    }

    // Add vinyl to cart
    @PostMapping("/add")
    public Cart addVinylToCart(
            @RequestParam Long cartId,
            @RequestParam Long vinylId,
            @RequestParam int quantity) {

        return cartService.addVinylToCart(cartId, vinylId, quantity);
    }
}