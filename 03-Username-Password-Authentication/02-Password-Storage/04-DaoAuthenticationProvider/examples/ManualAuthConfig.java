package com.example.securitytutorial.authprovider;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Ee configuration class, manam AuthenticationManager ni ela manually
 * create cheyalo chupistundi.
 *
 * Spring Boot aatomatic ga idi chala varaku chestundi, kani manam control
 * teeskuni, asalu venaka em jarugutundo chuddam. Idi custom authentication
 * logic rayadaniki chala useful.
 */
@Configuration
public class ManualAuthConfig {

    /**
     * Ekkada manam mana sontha AuthenticationManager bean ni create chestunnam.
     * Ee bean create cheyadam valla, manam Spring Boot default behavior ni override chestunnam.
     *
     * @param userDetailsService Mana custom UserDetailsService (Spring deenini aatomatic ga inject chestundi).
     * @param passwordEncoder Mana PasswordEncoder bean (idi kuda aatomatic ga inject avutundi).
     * @return A fully configured AuthenticationManager.
     */
    @Bean
    public AuthenticationManager authenticationManager(
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {

        // Step 1: DaoAuthenticationProvider ni create cheddam.
        // Idi username/password authentication ki standard provider.
        DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();

        // Step 2: Mana custom UserDetailsService ni ee provider ki set cheddam.
        // Ippudu ee provider ki, user details ni ela load cheyalo telusu.
        authenticationProvider.setUserDetailsService(userDetailsService);

        // Step 3: Mana PasswordEncoder ni kuda ee provider ki set cheddam.
        // Ippudu ee provider ki, password ni ela verify cheyalo telusu.
        authenticationProvider.setPasswordEncoder(passwordEncoder);

        // Step 4: ProviderManager ni create cheddam.
        // ProviderManager anedi AuthenticationManager yokka common implementation.
        // Daani constructor lo, manam use cheyali anukuntunna providers list ni pass cheyali.
        // Manam ippudu okate provider (DaoAuthenticationProvider) use chestunnam.
        return new ProviderManager(authenticationProvider);
    }
}