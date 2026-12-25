package com.subha;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    static void main() {
        ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
//        OrderService bean = context.getBean("orderService", OrderService.class);
//        System.out.println("#".repeat(50));
//        bean.placeOrder();

        TransferService transferService = context.getBean("transferService1", TransferService.class);
        transferService.transfer();
    }
}
