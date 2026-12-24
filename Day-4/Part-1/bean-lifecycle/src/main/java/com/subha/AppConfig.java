package com.subha;

import org.springframework.context.annotation.*;

@Configuration
@ComponentScan("com.subha")
public class AppConfig {

//    Custom Method
    public void demo(){
        System.out.println("Hurrah! I am getting called.");
    }

//    Making the bean of CartService
    @Bean(initMethod = "startBean",destroyMethod = "stop")
//    @Lazy
    @Scope("prototype")
    public CartService getCartServiceBean(){
        System.out.println("Bean created.");
        return new CartService();
    }
}
