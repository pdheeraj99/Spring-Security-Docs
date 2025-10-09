package com.example.securitytutorial.passwordstorage;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Ee configuration class lo, manam PasswordEncoder bean ni create chestunnam.
 * Idi Spring application anthatiki oka standard password encoder ni andistundi (provides).
 */
@Configuration
public class PasswordEncoderConfig {

    /**
     * Ee method oka PasswordEncoder bean ni define chestundi.
     * Spring lo ila oka bean declare cheste, Spring Security aatomatic ga deenini
     * authentication process lo use cheskuntundi. Manam prathi sari manually inject
     * cheyalsina avasaram ledu.
     *
     * @return a PasswordEncoder instance.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        // Option 1: DelegatingPasswordEncoder (Recommended)
        // Idi best approach. Ekkada manam direct ga BCrypt or Argpon2 lanti specific
        // encoder ni cheppakarledu. `createDelegatingPasswordEncoder` aatomatic ga
        // modern, secure defaults (like BCrypt) tho oka manager encoder ni create chestundi.
        // Idi password hashes mundu `{bcrypt}` lanti ID ni add chestundi, so future lo
        // encoding algorithms marchadam easy avutundi.
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();

        // Option 2: Specific Encoder (like BCrypt)
        // Meeru specific ga BCrypt matrame vadali anukunte, ila kuda cheyochu.
        // Spring Boot is smart enough to often wrap this in a DelegatingPasswordEncoder
        // for you anyway. Kani, Option 1 is more explicit and clear.
        // return new BCryptPasswordEncoder();
    }
}