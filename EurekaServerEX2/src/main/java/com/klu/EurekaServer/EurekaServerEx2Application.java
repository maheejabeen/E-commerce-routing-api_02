package com.klu.EurekaServer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekaServerEx2Application {

	public static void main(String[] args) {
		SpringApplication.run(EurekaServerEx2Application.class, args);

		System.out.println("=====================================");
		System.out.println(" Eureka Server Started Successfully");
		System.out.println(" Running on http://localhost:8761");
		System.out.println("=====================================");
	}

}
