package com.example.defaultauth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DefaultAuthApplication {

	/**
	 * Main method to start the Spring Boot application.
	 * @param args command line arguments
	 */
	public static void main(String[] args) {
		SpringApplication.run(DefaultAuthApplication.class, args);
	}

	/**
	 * Manam test cheyadaniki oka simple endpoint.
	 * Ee endpoint `/` path lo untundi.
	 * Spring Security default ga ee endpoint ni secure chestundi.
	 * So, deenini access cheyalante manam login avvali.
	 * @return A welcome message.
	 */
	@GetMapping("/")
	public String home() {
		return "<h1>Welcome, User!</h1><p>You have successfully logged in. 🎉</p>";
	}
}