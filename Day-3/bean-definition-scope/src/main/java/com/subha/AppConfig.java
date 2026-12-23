package com.subha;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@ComponentScan
public class AppConfig {

    @Bean
    public User createUser1(){
        System.out.println("User Rohan created.");
        return new User("Rohan",45);
    }

    @Bean
    public User createUser2(){
        System.out.println("User Mohan created.");
        return new User("Mohan",89);
    }
}
