package com.example.securitytutorial.ldap;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ldap.core.support.BaseLdapPathContextSource;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.ldap.LdapBindAuthenticationManagerFactory;
import org.springframework.security.ldap.server.EmbeddedLdapServerContextSourceFactoryBean;
import org.springframework.security.ldap.server.UnboundIdContainer;

import static org.springframework.security.config.Customizer.withDefaults;

/**
 * Ee configuration class, LDAP authentication ni ela setup cheyalo chupistundi.
 * Manam oka embedded UnboundID LDAP server ni start chesi, daanitho
 * Spring Security ni integrate chestam.
 */
@Configuration
public class LdapAuthConfig {

    /**
     * Step 1: Embedded LDAP Server ni configure cheyadam.
     * Ee bean, application start ayinappudu, oka in-memory LDAP server ni
     * start chestundi. Testing kosam idi chala useful.
     *
     * @return A factory bean that manages the embedded LDAP server.
     */
    @Bean
    public EmbeddedLdapServerContextSourceFactoryBean contextSourceFactoryBean() {
        // `fromEmbeddedLdapServer` anedi oka helper method, idi UnboundID server ni setup chestundi.
        EmbeddedLdapServerContextSourceFactoryBean factory =
                EmbeddedLdapServerContextSourceFactoryBean.fromEmbeddedLdapServer();
        // Use a random free port for the LDAP server to avoid conflicts.
        factory.setPort(0);
        return factory;
    }

    /**
     * Step 2: AuthenticationManager ni LDAP tho pani cheyadaniki configure cheyadam.
     * Ekkada manam `LdapBindAuthenticationManagerFactory` ni use chestunnam.
     * Idi AuthenticationManager ni create cheyadaniki help chestundi, adi specifically
     * LDAP "bind" operation tho pani chestundi.
     *
     * @param contextSource The LDAP context source, created by the factory bean above.
     * @return A fully configured AuthenticationManager for LDAP.
     */
    @Bean
    public AuthenticationManager authenticationManager(BaseLdapPathContextSource contextSource) {
        LdapBindAuthenticationManagerFactory factory = new LdapBindAuthenticationManagerFactory(contextSource);

        // Step 2a: User DN (Distinguished Name) pattern ni set cheddam.
        // Spring Security ki, login lo ichina username tho user ni ela vethakalo (search) cheppali.
        // "{0}" anedi username placeholder. So, user 'admin' tho login avuthunte,
        // Spring Security "uid=admin,ou=people" ane DN tho bind avadaniki try chestundi.
        factory.setUserDnPatterns("uid={0},ou=people");

        // Step 2b: Group search base ni set cheddam.
        // Idi user yokka roles (groups) ni ekkada vethakalo cheptundi.
        // 'ou=groups' ante, roles antha "groups" organizational unit lo unnai ani artham.
        factory.setGroupSearchBase("ou=groups");

        return factory.createAuthenticationManager();
    }

    /**
     * Step 3: SecurityFilterChain ni configure cheyadam.
     * Manam form login and http basic ni enable chestunnam.
     * Ee configuration, manam create chesina `AuthenticationManager` bean ni
     * aatomatic ga use cheskuntundi.
     */
    @Bean
    public HttpSecurity httpSecurity(HttpSecurity http, AuthenticationManager authenticationManager) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().authenticated()
                )
                .authenticationManager(authenticationManager) // Manually set the AuthManager
                .formLogin(withDefaults())
                .httpBasic(withDefaults());
        return http;
    }
}