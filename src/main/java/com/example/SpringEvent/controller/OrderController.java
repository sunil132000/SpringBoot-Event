package com.example.SpringEvent.controller;

import com.example.SpringEvent.services.OrderService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("orders")
@RestController
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService, OrderService orderService1){

        this.orderService = orderService1;
    }

    @PostMapping("/{orderId}")
        public String placeOrder(@PathVariable String orderId){
        orderService.createOrder(orderId);
        return "Order placed successfully"+orderId;
        }
}
