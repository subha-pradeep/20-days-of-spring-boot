package com.subha.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
@Qualifier("cp")
public class CardPayment implements PaymentService{
    @Override
    public void pay(Double amount) {
        System.out.println("₹"+amount+" is paid through card.");
    }
}
