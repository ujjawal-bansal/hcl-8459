package com.microservice.hrms_microservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HrmsMicroserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(HrmsMicroserviceApplication.class, args);
		System.out.println("you are the gateway");
	}
	

}
