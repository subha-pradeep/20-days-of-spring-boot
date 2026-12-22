package com.subha;

import com.subha.payment.CardPayment;
import com.subha.payment.PaymentService;
import com.subha.payment.UpiPayment;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan("com.subha")
public class AppConfig {

    @Bean
    public User createUser(){
        return new User("Raman",78);
    }

    @Bean
    @Primary
    @Qualifier("cp")
    public PaymentService createCardPayment(){
        return new CardPayment();
    }

    @Bean
    @Qualifier("upi")
    public PaymentService createUpiPayment(){
        return new UpiPayment();
    }

    @Bean
    public OrderService createOrderService(PaymentService paymentService){
        return new OrderService(paymentService);
    }
}
