package com.subha.payment;

public class UpiPayment implements PaymentService{
    @Override
    public void pay(Double amount) {
        System.out.println("₹"+amount+" is paid through UPI.");
    }
}
