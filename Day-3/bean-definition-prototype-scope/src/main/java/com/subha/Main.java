package com.subha;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {
    static void main() {
        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);

//        C-1 :- Prototype scope: a new object for every request.
//        createUser1() is marked @Scope("prototype"), so Spring creates nothing at startup.
//        Each getBean() call below runs the method again and returns a new User.
//        Result: "User Rohan created." prints twice, and bean1==bean2 is false.
//        There is one bean definition here, but two separate objects.

//        User bean1 = context.getBean("createUser1",User.class);
//        User bean2 = context.getBean("createUser1",User.class);
//        System.out.println(bean1==bean2);

//        C-2 :- Lazy singleton: created only when it is first needed.
//        createUser2() is a singleton, so by default Spring would create Mohan at startup (eager).
//        With @Lazy, Spring waits until something asks for him.
//        Nothing here fetches "createUser2", so "User Mohan created." never prints.
//        If he is fetched, he is created once, and every later fetch returns that same object.

//        C-3 :- @Lazy on beans that depend on each other (OrderService and PaymentService).
//        Step 1: @Lazy on PaymentService only.
//        OrderService is still eager and needs PaymentService, so Spring must create it at startup.
//        Result: both "Instance of ..." lines still print. @Lazy does not help here.
//        Step 2: @Lazy on OrderService as well.
//        Now both are lazy and main() fetches neither, so nothing asks for them.
//        Result: neither line prints.
//        If OrderService is fetched, both are created: OrderService first, then PaymentService.



    }
}
