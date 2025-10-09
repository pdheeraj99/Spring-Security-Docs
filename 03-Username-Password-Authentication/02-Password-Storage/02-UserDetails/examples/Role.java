package com.example.securitytutorial.user;

/**
 * Idi user roles ni represent chese simple class.
 * (e.g., "USER", "ADMIN")
 */
public class Role {

    private String name;

    public Role(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}