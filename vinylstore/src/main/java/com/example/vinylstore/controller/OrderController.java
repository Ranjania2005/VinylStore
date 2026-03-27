package com.example.vinylstore.controller;

import com.example.vinylstore.model.Order;
import com.example.vinylstore.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping("/checkout/{cartId}")
    public Order checkout(@PathVariable Long cartId) {
        return service.checkout(cartId);
    }
}