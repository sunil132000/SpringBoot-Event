package com.example.SpringEvent.listeners;

import com.example.SpringEvent.events.OrderCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationListener {
    @EventListener
    public void handleOrderCreatedSendEmail(OrderCreatedEvent event){
        System.out.println("sending email for order"+event.getOrderId());
    }
}
