package in.subha.boot_properties;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BootPropertiesApplication {

	public static void main(String[] args) {
		ApplicationContext run = SpringApplication.run(BootPropertiesApplication.class, args);
		System.out.println("after runners");
	}

}
