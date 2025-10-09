package com.example.securitytutorial.user;

import java.util.Set;

/**
 * Idi mana application yokka User domain model (JPA Entity anukondi).
 * Ee class ki Spring Security gurinchi em telidu. Idi just mana data ni represent chestundi.
 * Spring Security tho pani cheyadaniki, manam deenini `UserDetails` tho adapt cheyali.
 */
public class User {

    private Long id;
    private String username;
    private String password; // Idi DB lo unna hashed password
    private boolean enabled;
    private Set<Role> roles;

    // Constructors, Getters, and Setters

    public User(String username, String password, Set<Role> roles) {
        this.username = username;
        this.password = password;
        this.roles = roles;
        this.enabled = true;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }
}