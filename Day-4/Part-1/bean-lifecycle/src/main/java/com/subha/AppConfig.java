package com.subha;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.subha")
public class AppConfig {

//    Custom Method
    public void demo(){
        System.out.println("Hurrah! I am getting called.");
    }

//    Making the bean of CartService
/*    @Bean(initMethod = "start")
    public CartService getCartServiceBean(){
        return new CartService();
    }*/
}
