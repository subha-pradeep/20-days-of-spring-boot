package com.subha;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

//        AppConfig bean = context.getBean(AppConfig.class);
//        bean.demo();

//        OrderService bean1 = context.getBean(OrderService.class);
//        bean1.order();

        CartService bean2 = context.getBean("getCartServiceBean",CartService.class);
        bean2.getValue(1);

        context.close();
    }
}
