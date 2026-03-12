package com.challenge.digitalfactory.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;

@SpringBootApplication(scanBasePackages = "com.challenge.digitalfactory")
@EnableR2dbcRepositories(basePackages = "com.challenge.digitalfactory.infrastructure")
public class DigitalfactoryApplication {

	public static void main(String[] args) {
		SpringApplication.run(DigitalfactoryApplication.class, args);
	}

}
