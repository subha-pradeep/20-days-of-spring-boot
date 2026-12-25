package com.subha;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    static void main() {
        ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
//        1. By type only: fails now with NoUniqueBeanDefinitionException,
//           because beans.xml has two beans of type OrderService
//        context.getBean(OrderService.class).placeOrder();
//        2. By id and type: picks one exact bean, and no cast is needed
        OrderService bean1 = context.getBean("orderService1", OrderService.class);
//        3. By id only: also picks one exact bean, but returns an Object, so a cast is needed
        OrderService bean2 = (OrderService) context.getBean("orderService2");
        OrderService bean3 = (OrderService) context.getBean("orderService1");
        System.out.println(bean1==bean3);
        System.out.println(bean1==bean2);

//        Printing all bean names even those 2 PaymentServiceBeans without id.

        String[] beanDefinitionNames = context.getBeanDefinitionNames();
        for(String x:beanDefinitionNames){
            System.out.println(x);
        }

//        By alias: "basket" is an extra name of cartService1, given in its name attribute
        CartService bean4 = (CartService) context.getBean("basket");
        bean4.cart();

//        The id and the alias point to the same object, so == gives true
        CartService bean5 = context.getBean("cartService1",CartService.class);
        System.out.println(bean4==bean5);
    }
}
