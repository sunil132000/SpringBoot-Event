package com.example.SpringEvent.events;

public class OrderCreatedEvent {

    private final String orderId;

    public OrderCreatedEvent(String orderId){
        this.orderId=orderId;
    }

    public String getOrderId(){
        return  orderId;
    }
}
