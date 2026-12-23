package com.subha;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class PaymentService {

//    @Autowired
    private OrderService orderService;

    public PaymentService(){
        System.out.println("Instance of Payment Service is Created.");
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
