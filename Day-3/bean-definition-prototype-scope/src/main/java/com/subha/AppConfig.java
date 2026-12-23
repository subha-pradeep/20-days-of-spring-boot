package com.subha;

import org.springframework.context.annotation.*;
import org.springframework.stereotype.Component;

@Configuration
@ComponentScan
public class AppConfig {

    @Bean
    @Scope("prototype")
    public User createUser1(){
        System.out.println("User Rohan created.");
        return new User("Rohan",45);
    }

    @Bean
    @Lazy
    public User createUser2(){
        System.out.println("User Mohan created.");
        return new User("Mohan",89);
    }
}
