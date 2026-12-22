package com.subha;

import com.subha.payment.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    @Autowired
    private PaymentService paymentService;



    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println(paymentService.getClass().getSimpleName());
    }


    public OrderService() {
        this.paymentService = paymentService;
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
