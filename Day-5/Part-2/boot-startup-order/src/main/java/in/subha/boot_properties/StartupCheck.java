package in.subha.boot_properties;

import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Order(2)
public class StartupCheck implements CommandLineRunner {
    @Override
    public void run(String... args) {
        System.out.println("StartupCheck is running");
        System.out.println(Arrays.toString(args));
    }
}
