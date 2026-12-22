package com.subha;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main() {
        ApplicationContext context= new AnnotationConfigApplicationContext(AppConfig.class);
        OrderService bean = context.getBean(OrderService.class);
        bean.finalOrder(67899.78);
    }
}
