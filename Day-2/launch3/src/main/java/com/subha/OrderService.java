package com.subha;

import com.subha.payment.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;


public class OrderService {
    private PaymentService paymentService;

    @Autowired
    public OrderService(@Qualifier("cp") PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println(paymentService.getClass().getSimpleName());
    }

    @Autowired
    public void setPaymentService(@Qualifier("upi") PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void finalOrder(Double amount){
        System.out.println(paymentService.getClass().getSimpleName());
        new CartService().addToCart();
        paymentService.pay(amount);
        System.out.println("Order Placed.");
    }
}
