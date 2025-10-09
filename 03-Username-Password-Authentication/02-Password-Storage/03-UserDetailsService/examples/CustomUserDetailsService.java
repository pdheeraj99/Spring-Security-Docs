package com.example.securitytutorial.user;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Idi mana custom UserDetailsService implementation.
 * Ee class Spring Security ki, mana application users ni ela load cheyalo cheptundi.
 *
 * @Service annotation tho deenini oka Spring bean ga mark chestunnam, so that
 * Spring can inject it wherever it's needed (like into the DaoAuthenticationProvider).
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    // Manam UserRepository ni constructor injection dwara teeskuntunnam.
    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Ee method Spring Security yokka `DaoAuthenticationProvider` nunchi call avtundi.
     * Deeni pani, ichina `username` tho user ni mana data source (e.g., database) nunchi load cheyadam.
     *
     * @param username the username identifying the user whose data is required.
     * @return a fully populated user record (never `null`)
     * @throws UsernameNotFoundException if the user could not be found or the user has no
     * GrantedAuthority.
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Step 1: UserRepository ni use chesi database lo user kosam search cheddam.
        // `findByUsername` method manaki `Optional<User>` istundi.
        User user = userRepository.findByUsername(username)
                // Step 2: User dorakapothe (`Optional` is empty), manam `UsernameNotFoundException`
                // throw cheyali. Spring Security ee exception ni chusi, authentication fail ayyindani
                // ardham cheskuntundi. It's very important to throw this specific exception.
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found with username: " + username));

        // Step 3: User dorikithe, manam daanini mana `CustomUserDetails` adapter/wrapper class lo
        // petti return chestam. Ee `CustomUserDetails` object `UserDetails` type lo undi,
        // so Spring Security daanini ardham cheskogaladhu (can understand it).
        return new CustomUserDetails(user);
    }
}