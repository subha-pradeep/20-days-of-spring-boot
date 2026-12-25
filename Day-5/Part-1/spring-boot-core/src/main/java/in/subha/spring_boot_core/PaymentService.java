package in.subha.spring_boot_core;

import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    public PaymentService() {
        System.out.println("The bean of PaymentService is created.");
    }

    public void pay(){
        System.out.println("Payment is successfully done.");
    }
}
