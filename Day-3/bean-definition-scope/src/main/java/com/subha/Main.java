package com.subha;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {
    static void main() {
        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);

//        OrderService bean1 = context.getBean(OrderService.class);
//        OrderService bean2 = context.getBean(OrderService.class);

        User bean1 = context.getBean("createUser1",User.class);
        User bean2 = context.getBean("createUser2",User.class);
        System.out.println(bean1==bean2);
    }
}
