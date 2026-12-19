package com.coder.launch1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Launch1Application {

	public static void main(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(Launch1Application.class, args);
        // By-default it runs at port 8080, but we can change the port at
        // application.property using "server.port"

        String port=run.getEnvironment().getProperty("local.server.port");
        Integer p=Integer.valueOf(port);
        System.out.println("The application is running in port "+p);
	}

}
