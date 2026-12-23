package com.subha;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private PaymentService paymentService;

    public OrderService(@Lazy PaymentService paymentService){
        this.paymentService=paymentService;
        System.out.println("Instance of Order Service is Created.");
    }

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
