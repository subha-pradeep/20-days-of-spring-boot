package com.subha;

public class PaymentService {

    private String type;
    private Integer retryCount;

    public PaymentService(String type,Integer retryCount){
        this.type=type;
        this.retryCount=retryCount;
        System.out.println("PaymentService bean instantiated.");
    }

    public void pay(){
        System.out.println("The mode of payment is "+type);
        System.out.println("The number of retry is "+retryCount);
        System.out.println("Payment Successful.");
    }
}
