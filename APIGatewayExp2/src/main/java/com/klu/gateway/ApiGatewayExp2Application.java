package com.klu.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApiGatewayExp2Application {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayExp2Application.class, args);

		System.out.println("================================");
		System.out.println(" API Gateway Started...");
		System.out.println("================================");
	}

}
