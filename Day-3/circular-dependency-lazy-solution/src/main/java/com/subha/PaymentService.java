package com.subha;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PaymentService {
    private OrderService orderService;

    public PaymentService(OrderService orderService){
        this.orderService=orderService;
        System.out.println("-".repeat(50));
        System.out.println("Instance of Payment Service is Created.");
        System.out.println("-".repeat(50));
    }

    @Autowired
    public void setOrderService(OrderService orderService) {
        this.orderService = orderService;
    }

    public void pay(){
        orderService.paymentDetails();
        System.out.println("Payment successful.🎉");
    }
}
