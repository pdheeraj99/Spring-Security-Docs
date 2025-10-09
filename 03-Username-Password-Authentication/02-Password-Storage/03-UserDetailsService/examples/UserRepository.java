package com.example.securitytutorial.user;

import java.util.Optional;

/**
 * Idi oka simple repository interface anukondi.
 * Spring Data JPA lo, manam ila interface create cheste, Spring aatomatic ga
 * daaniki implementation generate chestundi.
 *
 * Ee interface, username batti database nunchi User entity ni fetch cheyadaniki
 * manaki help chestundi.
 */
public interface UserRepository {

    /**
     * Finds a user by their username.
     * @param username the username to search for.
     * @return an Optional containing the user if found, or an empty Optional otherwise.
     */
    Optional<User> findByUsername(String username);
}