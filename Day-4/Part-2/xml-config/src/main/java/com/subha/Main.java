package com.subha;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    static void main() {
        ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
//        By type: no cast needed, but it fails if two beans have this type
        context.getBean(OrderService.class).placeOrder();
//        By id (name): returns an Object, so a cast is needed
        OrderService bean = (OrderService) context.getBean("orderService");
        bean.placeOrder();
    }
}
