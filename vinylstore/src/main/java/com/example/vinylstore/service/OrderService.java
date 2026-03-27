package com.example.vinylstore.service;

import com.example.vinylstore.model.Cart;
import com.example.vinylstore.model.CartItem;
import com.example.vinylstore.model.Order;
import com.example.vinylstore.model.OrderItem;
import com.example.vinylstore.repository.CartRepository;
import com.example.vinylstore.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final CartRepository cartRepo;
    private final OrderRepository orderRepo;

    // Constructor Injection (Best Practice)
    public OrderService(CartRepository cartRepo,
                        OrderRepository orderRepo) {
        this.cartRepo = cartRepo;
        this.orderRepo = orderRepo;
    }

    // Checkout → Convert Cart into Order
    public Order checkout(Long cartId) {

        // Get cart from DB
        Cart cart = cartRepo.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        Order order = new Order();

        double total = 0;

        for (CartItem ci : cart.getCartItems()) {

            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setVinylTitle(ci.getVinyl().getTitle());
            oi.setQuantity(ci.getQuantity());
            oi.setPrice(ci.getVinyl().getPrice());

            total += oi.getPrice() * oi.getQuantity();

            // add item to order
            order.getItems().add(oi);
        }

        order.setTotalAmount(total);

        // save order
        return orderRepo.save(order);
    }
}