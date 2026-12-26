package in.subha.boot_properties;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BootPropertiesApplication {

	public static void main(String[] args) {
		ApplicationContext run = SpringApplication.run(BootPropertiesApplication.class, args);
		PaymentGateway bean = run.getBean(PaymentGateway.class);
//		bean.setType("UPI");
//		bean.setRetryCount(9);

		System.out.println(bean.getType());
		System.out.println(bean.getRetryCount());
	}

}
