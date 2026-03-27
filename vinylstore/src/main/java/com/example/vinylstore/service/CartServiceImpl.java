package com.example.vinylstore.service;

import com.example.vinylstore.model.Cart;
import com.example.vinylstore.model.CartItem;
import com.example.vinylstore.model.Vinyl;
import com.example.vinylstore.repository.CartItemRepository;
import com.example.vinylstore.repository.CartRepository;
import com.example.vinylstore.repository.VinylRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private VinylRepository vinylRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Override
    public Cart createCart() {
        Cart cart = new Cart();
        return cartRepository.save(cart);
    }

    @Override
    public Cart getCartById(Long cartId) {
        return cartRepository.findById(cartId).orElse(null);
    }

    @Override
    public Cart addVinylToCart(Long cartId, Long vinylId, int quantity) {

        Cart cart = cartRepository.findById(cartId).orElse(null);
        Vinyl vinyl = vinylRepository.findById(vinylId).orElse(null);

        if (cart == null || vinyl == null) {
            return null;
        }

        CartItem cartItem = new CartItem();
        cartItem.setCart(cart);
        cartItem.setVinyl(vinyl);
        cartItem.setQuantity(quantity);

        cartItemRepository.save(cartItem);

        cart.getCartItems().add(cartItem);

        return cartRepository.save(cart);
    }
}