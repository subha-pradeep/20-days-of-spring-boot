package com.subha;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.subha")
public class AppConfig {

    @Bean
    public User createUser(){
        return new User("Raman",78);
    }
}
