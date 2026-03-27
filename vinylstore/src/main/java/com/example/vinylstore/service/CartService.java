package com.example.vinylstore.service;

import com.example.vinylstore.model.Cart;

public interface CartService {

    Cart createCart();

    Cart getCartById(Long cartId);

    Cart addVinylToCart(Long cartId, Long vinylId, int quantity);
}