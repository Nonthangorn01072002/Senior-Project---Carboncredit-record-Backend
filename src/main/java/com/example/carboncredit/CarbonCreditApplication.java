package com.example.carboncredit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CarbonCreditApplication {

	public static void main(String[] args) {
		System.setProperty("server.servlet.context-path", "/carboncredit");
		SpringApplication.run(CarbonCreditApplication.class, args);
	}

}
