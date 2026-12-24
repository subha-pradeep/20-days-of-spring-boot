package com.subha;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {
        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);

//        AppConfig bean = context.getBean(AppConfig.class);
//        bean.demo();

//        OrderService bean1 = context.getBean(OrderService.class);
//        bean1.order();

        CartService bean2 = context.getBean(CartService.class);
        bean2.getValue(1);
    }
}
