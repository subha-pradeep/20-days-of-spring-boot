package com.subha;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.util.HashMap;

//@Component
public class CartService implements
        BeanNameAware,
        ApplicationContextAware/*,InitializingBean*/ {

    private HashMap<Integer,String> map=new HashMap<>();

    public CartService(){
        System.out.println("CartService instantiated.");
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
/*    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("This is initialization due to InitializingBean Interface");
        map.put(1,"Aman");
        map.put(2,"Rahul");
        System.out.println("Bean is ready to use.");
    }*/

    // Custom method
    public void getValue(Integer key){
        System.out.println("The corresponding value of key "+key+" is "+map.get(key));
    }

    // If we create the bean using @Configuration and @Bean then we must pass the init
    public void start(){
        System.out.println("This is start method used for initialization.");
        map.put(1,"Aman");
        map.put(2,"Rahul");
        System.out.println("Bean is ready to use.");
    }
}
