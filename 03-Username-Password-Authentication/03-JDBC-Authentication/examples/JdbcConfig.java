package com.example.securitytutorial.jdbc;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.jdbc.JdbcDaoImpl;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;

import javax.sql.DataSource;

/**
 * Ee configuration class, JDBC Authentication ni ela setup cheyalo chupistundi.
 * Manam oka embedded H2 database ni create chesi, daantlo user details store chesi,
 * Spring Security tho authenticate cheddam.
 */
@Configuration
public class JdbcConfig {

    /**
     * Step 1: DataSource Bean ni create cheyadam.
     * DataSource anedi database connection ki entry point.
     * Manam ikkada testing kosam H2 embedded database ni use chestunnam.
     *
     * @return a configured DataSource.
     */
    @Bean
    public DataSource dataSource() {
        return new EmbeddedDatabaseBuilder()
                // Use H2 in-memory database
                .setType(EmbeddedDatabaseType.H2)
                // Spring Security provides a default schema file for users and authorities.
                // Ee line aa script ni run chesi, manaki kavalsina tables ni create chestundi.
                // Chala convenient!
                .addScript(JdbcDaoImpl.DEFAULT_USER_SCHEMA_DDL_LOCATION)
                .build();
    }

    /**
     * Step 2: UserDetailsManager (JdbcUserDetailsManager) Bean ni create cheyadam.
     * Ee bean, Spring Security ki database tho ela matladalo cheptundi.
     * Idi UserDetailsService yokka oka powerful version, endukante idi users ni
     * create/update/delete cheyagaladu.
     *
     * @param dataSource The DataSource bean we created above (auto-injected by Spring).
     * @param passwordEncoder The PasswordEncoder bean (auto-injected by Spring).
     * @return A UserDetailsManager that is connected to our database.
     */
    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource, PasswordEncoder passwordEncoder) {
        // Create two sample users.
        UserDetails user = User.builder()
                .username("user")
                // IMPORTANT: Passwords MUST be encoded before saving to the database.
                .password(passwordEncoder.encode("password"))
                .roles("USER")
                .build();

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("password"))
                .roles("USER", "ADMIN")
                .build();

        // JdbcUserDetailsManager is the implementation that works with a DataSource.
        JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);

        // For this example, we'll create the users programmatically when the application starts.
        // A check is added to prevent errors on application restart.
        if (!jdbcUserDetailsManager.userExists(user.getUsername())) {
            jdbcUserDetailsManager.createUser(user);
        }
        if (!jdbcUserDetailsManager.userExists(admin.getUsername())) {
            jdbcUserDetailsManager.createUser(admin);
        }

        // Return the configured manager. Spring Security will now use this to authenticate users.
        return jdbcUserDetailsManager;
    }

    /**
     * Step 3: PasswordEncoder Bean.
     * Database lo passwords plain text lo undakudadu. So, ee bean chala avasaram.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
}