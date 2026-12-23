package com.subha;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class OrderService {

//    @Autowired
    private PaymentService paymentService;

    public OrderService(){
        System.out.println("Instance of Order Service is Created.");
    }

    @Autowired
    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void order(){
        paymentService.pay();
        System.out.println("Ordered successfully.");
    }

    public void paymentDetails(){
        System.out.println("Payment details shared.");
    }
}
