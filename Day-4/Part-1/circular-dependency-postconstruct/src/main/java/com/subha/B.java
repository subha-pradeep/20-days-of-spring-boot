package com.subha;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class B {
    private A a;

    B(){
        System.out.println("Object of class B is instantiated.");
    }

    public void setA(A a){
        this.a=a;
        System.out.println("setA called.");
    }

    @PostConstruct
    public void printA(){
        System.out.println(a);
    }
}
