package com.example.securitytutorial.formlogin;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Idi oka simple Spring MVC Controller.
 * Deeni okkate pani, mana custom login page ni user ki chupinchadam.
 */
@Controller
public class LoginController {

    /**
     * Ee method, browser nunchi GET request `/login` ki vachinappudu trigger avutundi.
     * @return "login" ane string ni return chestundi.
     *         Thymeleaf lanti template engine, ee string ni chusi,
     *         `src/main/resources/templates/login.html` file ni render chestundi.
     */
    @GetMapping("/login")
    public String login() {
        return "login"; // Returns the view name "login" which maps to login.html
    }
}