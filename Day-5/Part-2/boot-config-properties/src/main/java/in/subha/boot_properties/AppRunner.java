package in.subha.boot_properties;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class AppRunner implements ApplicationRunner {

    private final PaymentGateway paymentGateway;

    public AppRunner(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }


    @Override
    public void run(ApplicationArguments args) throws Exception {
        paymentGateway.print();
    }
}
