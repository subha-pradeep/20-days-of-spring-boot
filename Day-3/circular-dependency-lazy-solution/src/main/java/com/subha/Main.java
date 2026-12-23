package com.subha;

import org.springframework.beans.factory.BeanCreationException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        try{
            ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
            System.out.println("-".repeat(10));

//            Only instance of Order Service is created because PaymentService was never called.
//            context.getBean(OrderService.class);
//            context.getBean(OrderService.class);
//            context.getBean(OrderService.class);

            context.getBean(OrderService.class).order();
            context.getBean(OrderService.class).order();
            context.getBean(OrderService.class).order();
        }catch(Throwable e){
            while(e!=null){
                System.out.print(e.getClass().getSimpleName()+" --> ");
                if(e instanceof BeanCreationException b){
                    System.out.println(b.getBeanName());
                }
                e=e.getCause();
            }
        }
    }
}
