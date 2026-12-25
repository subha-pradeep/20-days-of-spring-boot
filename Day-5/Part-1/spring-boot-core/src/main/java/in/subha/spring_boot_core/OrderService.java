package in.subha.spring_boot_core;

import org.springframework.stereotype.Component;

@Component
public class OrderService {

    private PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService=paymentService;
        System.out.println("The bean of OrderService is created.");
    }

    public void order(){
        paymentService.pay();
        System.out.println("Ordered Successfully");
    }
}
