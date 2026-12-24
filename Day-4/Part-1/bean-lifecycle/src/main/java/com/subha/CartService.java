package com.subha;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.util.HashMap;

//@Component
public class CartService implements
        BeanNameAware,
        ApplicationContextAware,InitializingBean, DisposableBean {

    @Autowired
    private PaymentService paymentService;
    private HashMap<Integer,String> map=new HashMap<>();

    public CartService(){
        System.out.println("CartService instantiated.");
        System.out.println("The reference of paymentService contains "+paymentService);
    }

//    Implementing methods of ApplicationContextAware interface
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("The name of IOC container is "+applicationContext.getClass());
    }

//    Implementing methods of BeanNameAware interface
    @Override
    public void setBeanName(String name) {
        System.out.println("The name of the bean is "+name);
    }

//    Implementing methods of InitializingBean interface
    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("*".repeat(50));
        System.out.println("*".repeat(50));
        System.out.println("This is initialization due to InitializingBean Interface");
        map.put(1,"Aman");
        map.put(2,"Rahul");
        System.out.println("Bean is ready to use.");
    }

    // Using PostConstruct
    @PostConstruct
    public void start(){
        System.out.println("*".repeat(50));
        System.out.println("*".repeat(50));
        System.out.println("This is start method used for initialization using @PostConstruct annotation.");
        System.out.println("The reference of paymentService contains "+paymentService);
        map.put(1,"Aman");
        map.put(2,"Rahul");
        System.out.println("Bean is ready to use.");
    }

    public void startBean(){
        System.out.println("*".repeat(50));
        System.out.println("*".repeat(50));

        System.out.println("This is startBean method used for initialization.");
        System.out.println("The reference of paymentService contains "+paymentService);
        map.put(1,"Aman");
        map.put(2,"Rahul");
        System.out.println("Bean is ready to use.");

        System.out.println("*".repeat(50));
        System.out.println("*".repeat(50));
    }

    // Custom method
    public void getValue(Integer key){
        System.out.println("The corresponding value of key "+key+" is "+map.get(key));
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("-".repeat(50));
        map.clear();
        System.out.println("Bean is getting destroyed using DisposableBean Interface.");
    }

    public void stop(){
        System.out.println("-".repeat(50));
        map.clear();
        System.out.println("Bean is getting destroyed using destroyMethod of Bean");
        System.out.println("-".repeat(50));
    }

    @PreDestroy
    public void cleanUp(){
        System.out.println("-".repeat(50));
        System.out.println("Bean is getting destroyed using @PreDestroy.");
    }
}
