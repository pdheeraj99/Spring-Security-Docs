package com.example.customauth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@SpringBootApplication
@Controller
public class CustomAuthApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomAuthApplication.class, args);
	}

	/**
	 * Ee endpoint public ga undali. Evaraina access cheyochu.
	 * Manam deenini security configuration lo permitAll() cheddam.
	 */
	@GetMapping("/")
	@ResponseBody
	public String publicHome() {
		return "<h1>Welcome to the Public Home Page! 🌍</h1><p>Anyone can see this.</p><a href='/private'>Go to Private Page</a>";
	}

	/**
	 * Ee endpoint secure ga undali. Login ayina vallu matrame chudali.
	 */
	@GetMapping("/private")
	@ResponseBody
	public String privateHome() {
		return "<h1>Welcome to the Private Page! 🤫</h1><p>Only cool people who are logged in can see this. 🎉</p>";
	}

	/**
	 * Ee endpoint mana custom login page ni chupistundi.
	 * Spring Security, user login cheyyakapothe, ee page ki redirect chestundi.
	 * @return The name of the HTML template to render ("login").
	 */
	@GetMapping("/login")
	public String login() {
		// Thymeleaf will look for a file named "login.html" in src/main/resources/templates
		return "login";
	}
}