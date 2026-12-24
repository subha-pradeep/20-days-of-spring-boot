package com.subha;

import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//@Component
//public class OrderService implements BeanNameAware {
//    @Autowired
//    private PaymentService paymentService;
//
//    public OrderService() {
//        System.out.println("-".repeat(50));
//        System.out.println("OrderService instantiated.");
//        System.out.println(paymentService);
//        System.out.println("-".repeat(50));
//    }
//
//    public void order(){
//        System.out.println("-".repeat(50));
//        System.out.println("This is the order method inside OrderService.");
//        System.out.println(paymentService);
//        System.out.println("-".repeat(50));
//    }
//
//    @Override
//    public void setBeanName(String name) {
//        System.out.println("The name of the bean of OrderService is "+name);
//    }
//}
