package in.subha.boot_properties;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {

    private PaymentProperties paymentProperties;

    public PaymentGateway(PaymentProperties paymentProperties){
        this.paymentProperties=paymentProperties;
        System.out.println("constructor: " + paymentProperties.getType());
    }

    @PostConstruct
    public void init() {
        System.out.println("@PostConstruct");
    }

    public void print(){
        System.out.println(paymentProperties.getType());
        System.out.println(paymentProperties.getRetryCount());
        System.out.println(paymentProperties.getEnabled());
        System.out.println(paymentProperties.getTimeout());
    }
}
