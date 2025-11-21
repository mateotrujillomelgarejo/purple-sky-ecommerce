package com.purplesky.order.controller;

import com.purplesky.order.model.Order;
import com.purplesky.order.service.OrderService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service){ this.service = service; }

    @PostMapping("/guest")
    public Order createGuestOrder(@Valid @RequestBody Order order) {
        order.setOrderDate(new Date());
        order.setStatus("PENDIENTE");
        return service.saveOrder(order);
    }

    @GetMapping("/guest/{email}")
    public List<Order> getGuestOrders(@PathVariable String email){
        return service.findByGuestEmail(email);
    }

    @GetMapping public List<Order> getOrders(){ return service.getAllOrders();}
    @GetMapping("/{id}") public Order getOrder(@PathVariable Long id){ return service.getOrder(id);}
    @DeleteMapping("/{id}") public void deleteOrder(@PathVariable Long id){ service.deleteOrder(id);}
}