package com.example.SpringEvent.services;

import com.example.SpringEvent.events.OrderCreatedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import javax.sound.midi.Soundbank;

@Service
public class OrderService {

    private final ApplicationEventPublisher publisher;

    public OrderService(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    public void createOrder(String orderId){
        //order creation logic
        System.out.println("Order created "+ orderId);
        publisher.publishEvent(new OrderCreatedEvent(orderId));
    }
}
