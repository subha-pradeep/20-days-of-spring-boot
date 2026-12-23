package com.subha;

import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    private OrderService orderService;

    public PaymentService(OrderService orderService){
        this.orderService=orderService;
        System.out.println("Instance of Payment Service is Created.");
    }
}
