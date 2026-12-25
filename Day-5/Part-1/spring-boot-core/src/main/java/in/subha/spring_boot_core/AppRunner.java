package in.subha.spring_boot_core;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AppRunner implements CommandLineRunner {

    private OrderService orderService;

    public AppRunner(OrderService orderService){
        this.orderService=orderService;
        System.out.println("AppRunner is running.");
    }

    @Override
    public void run(String... args) throws Exception {
        orderService.order();
    }
}
