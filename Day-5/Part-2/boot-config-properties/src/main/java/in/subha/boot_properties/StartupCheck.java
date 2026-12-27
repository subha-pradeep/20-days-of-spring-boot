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
//        System.out.println("StartupCheck is running");
//        System.out.println(Arrays.toString(args));

        // If this runner throws an exception, AppRunner never runs: this one is @Order(2)
        // and AppRunner is @Order(3), so it would have been next. The rest of main is
        // skipped too, and the app stops with exit code 1 (0 means it ended normally).
        // Stopping early like this is called "fail fast".
//        throw new IllegalStateException("payment type is missing");
    }
}
