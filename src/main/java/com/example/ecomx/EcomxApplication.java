package com.example.ecomx;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class EcomxApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcomxApplication.class, args);
	}

}
