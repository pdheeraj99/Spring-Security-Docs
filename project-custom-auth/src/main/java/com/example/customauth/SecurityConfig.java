package com.example.customauth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Idi mana custom security configuration class. The heart of our project! ❤️
 * Ikkada manam Spring Security default behavior ni override chesi, prathi vishayanni
 * maname control teeskuntunnam.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Bean #1: The PasswordEncoder.
     * Manam password hashing kosam `DelegatingPasswordEncoder` ni use cheddam ani
     * Spring ki cheptunnam. Idi industry standard practice.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    /**
     * Bean #2: The UserDetailsService.
     * Manam ikkada Spring Security ki cheptunnam, "Users kosam ekkada vethakali?" ani.
     * Ee example lo, manam users ni memory lo ne create chestunnam (`InMemoryUserDetailsManager`).
     * Real-world lo, ikkada mana custom `UserDetailsService` implementation untundi
     * (adi database nunchi users ni load chestundi).
     */
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        // Manam iddari sample users ni create chestunnam.
        UserDetails user = User.builder()
                .username("user")
                .password(passwordEncoder.encode("password")) // IMPORTANT: Password ni encode cheyali!
                .roles("USER")
                .build();

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("password"))
                .roles("USER", "ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user, admin);
    }

    /**
     * Bean #3: The SecurityFilterChain.
     * Idi mana application ki security rulebook lantidi. Ekkada manam prathi rule ni
     * explicitly define chestam.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Step 1: Authorization Rules (Adhikara Niyamalu)
            .authorizeHttpRequests(authorize -> authorize
                // Ee line cheptundi: "/" and "/login" URLs ni evaraina access cheyochu.
                .mvcMatchers("/", "/login").permitAll()
                // Ee line cheptundi: Vere ye URL ni access cheyalanna, user authenticated ayyi undali.
                .anyRequest().authenticated()
            )
            // Step 2: Custom Login Configuration
            .formLogin(form -> form
                // Mana custom login page URL ni ikkada specify chestunnam.
                .loginPage("/login")
                // Login successful ayyaka, user ni `/private` page ki redirect chey.
                .defaultSuccessUrl("/private", true)
            )
            // Step 3: Logout Configuration
            .logout(logout -> logout
                // Logout successful ayyaka, user ni login page ki redirect chey,
                // kani ee saari "?logout" ane parameter tho.
                .logoutSuccessUrl("/login?logout")
            );

        return http.build();
    }
}