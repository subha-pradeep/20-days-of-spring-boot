package com.subha;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    /*
     * Task 10: what I learned about @Lazy and prototype beans
     *
     * Normal singleton : created at container startup. Destroy methods run on close().
     * @Lazy singleton  : created at the first getBean(). Destroy methods run on close(),
     *                    but only if the bean was created. If nobody asks for it, nothing runs.
     * Prototype        : a new object for every getBean(), so first == second is false.
     *                    The init methods run for each object, but Spring does not keep track
     *                    of it afterwards, so close() does not run its destroy methods.
     *                    Cleaning it up is our responsibility.
     *
     * Init order    : @PostConstruct, afterPropertiesSet(), initMethod
     * Destroy order : @PreDestroy, destroy(), destroyMethod
     */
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
