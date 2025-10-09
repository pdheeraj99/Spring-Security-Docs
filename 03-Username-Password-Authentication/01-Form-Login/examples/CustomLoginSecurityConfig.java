package com.example.securitytutorial.formlogin;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Mana custom Form Login configuration class.
 * Ikkada manam Spring Security ki cheptunnam, "Nuvvu default login page vaddu,
 * nenu cheppina custom page ni vadu" ani. 😎
 */
@Configuration
@EnableWebSecurity
public class CustomLoginSecurityConfig {

    /**
     * Ee SecurityFilterChain bean manaki custom login flow ni configure chestundi.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Step 1: Mundu ga, anni requests ki authentication avasaram ani cheptunnam.
            .authorizeHttpRequests(authorize -> authorize
                .anyRequest().authenticated()
            )
            // Step 2: Ikkada asalu magic undi! 🪄 formLogin() ni customize chestunnam.
            .formLogin(form -> form
                // .loginPage("/login") anedi mana custom login page URL ni specify chestundi.
                // Ippudu Spring Security, user login cheyyakapothe, ee URL ki redirect chestundi.
                .loginPage("/login")
                // .permitAll() anedi chala important! Idi "/login" URL ni andaru (login cheyyani vallu kuda)
                // access cheyadaniki permission istundi. Lekapothe, manam login page ne chudalemu! 😂
                .permitAll()
            );

        return http.build();
    }

    /**
     * Just for testing purposes, manam oka in-memory user ni create chestunnam.
     * Real applications lo, idi database nunchi vastundi. Adi manam next lessons lo chuddam.
     */
    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.withDefaultPasswordEncoder()
            .username("user")
            .password("password")
            .roles("USER")
            .build();
        return new InMemoryUserDetailsManager(user);
    }
}