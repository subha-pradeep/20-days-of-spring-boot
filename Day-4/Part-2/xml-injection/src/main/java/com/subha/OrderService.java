package com.subha;

public class OrderService {

    private PaymentService paymentService;

    public OrderService(PaymentService paymentService){
        this.paymentService=paymentService;
        System.out.println("OrderService bean is instantiated.");
    }

    public void placeOrder(){
        paymentService.pay();
        System.out.println("Order placed successfully.");
    }
}
