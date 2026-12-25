package com.subha;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class A {
    private B b;

    A(B b){
        System.out.println("Object of class A is instantiated.");
        this.b=b;
    }

    @PostConstruct
    public void init(){
        System.out.println("Post Construct of A.");
        b.setA(this);
    }
}
