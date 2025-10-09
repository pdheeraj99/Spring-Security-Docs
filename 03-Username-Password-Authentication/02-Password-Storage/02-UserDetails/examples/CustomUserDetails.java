package com.example.securitytutorial.user;

import org.springframework.security.core.CredentialsContainer;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.stream.Collectors;

/**
 * Idi mana custom UserDetails implementation.
 * Ee class, mana `User` domain object ni Spring Security ki ardham ayye `UserDetails`
 * format loki translate (or adapt) chestundi.
 *
 * It also implements `CredentialsContainer` for security best practices.
 */
public class CustomUserDetails implements UserDetails, CredentialsContainer {

    // Mana application-specific User object ni hold cheskuntundi.
    private final User user;

    public CustomUserDetails(User user) {
        this.user = user;
    }

    /**
     * Ee method, mana User object lo unna roles ni teeskuni,
     * vaatini `GrantedAuthority` objects ga convert chesi istundi.
     * Spring Security permissions kosam ee authorities ni use chestundi.
     * Manam convention prakaram, role names ki "ROLE_" prefix add chestam.
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName()))
                .collect(Collectors.toSet());
    }

    /**
     * User password ni return chestundi.
     * Idi database lo store chesina hashed password.
     */
    @Override
    public String getPassword() {
        return user.getPassword();
    }

    /**
     * Username ni return chestundi.
     */
    @Override
    public String getUsername() {
        return user.getUsername();
    }

    // --- Account Status Methods ---
    // Ee methods, user account status ni check cheyadaniki.
    // For simplicity, manam ippudu anni true return chestunnam.
    // Real applications lo, ee values mana User object lo unna
    // `isExpired`, `isLocked` lanti boolean fields nunchi ravali.

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return user.isEnabled();
    }

    /**
     * Idi `CredentialsContainer` interface nunchi vachina method.
     * Deeni pani, authentication process complete ayyaka, sensitive data
     * (like the password) ni memory nunchi clear cheyadam.
     *
     * Spring Security's `ProviderManager` aatomatic ga ee method ni call chestundi.
     * Manam deeni gurinchi worry avvalsina pani ledu, just implement cheste chalu.
     */
    @Override
    public void eraseCredentials() {
        // Note: Ee implementation lo, manam password ni null cheyyatledu,
        // endukante `user` object vere చోట్ల (in other places) use avvochu.
        // A better approach in a real app would be to have a mutable password field
        // in this wrapper class and clear it, or to ensure the wrapped `user` object
        // is not the original JPA entity itself if you plan to mutate it.
        // For now, this is a placeholder to show where the logic would go.
    }
}