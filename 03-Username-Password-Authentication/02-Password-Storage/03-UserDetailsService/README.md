# Lesson 2.3: `UserDetailsService` - The User Finder 🕵️

Namaste, friend! 🙏 Manam `UserDetails` gurinchi nerchukunnam, adi user ki ID card lantidi ani. Kani aa ID card ni evaru istharu? Ekkada nunchi thechi istharu? Aa panichesevade ee **`UserDetailsService`**.

## What is `UserDetailsService`? 🤔

`UserDetailsService` anedi Spring Security lo oka core interface. Idi oka DAO (Data Access Object) la pani chestundi. Deeni okkate responsibility:

**"Login avadaniki try chestunna user yokka username teeskuni, aa user details ni mana data source (database, LDAP, etc.) nunchi load chesi, oka `UserDetails` object roopamlo (in the form of) ivvadam."**

Ee interface lo okate okka method untundi:
*   `loadUserByUsername(String username)`: Ee method username ni input ga teeskuni, `UserDetails` object ni return chestundi. Okavela aa username tho user lekapothe, adi `UsernameNotFoundException` throw cheyali.

`DaoAuthenticationProvider` (manam next chuddam) ee service ni use cheskuni user data ni load chestundi.

## Creating a Custom `UserDetailsService` 🧑‍💻

Real-world applications lo, manam user data ni database lo store chestam. So, manam `UserDetailsService` ni implement chesi, mana database nunchi user ni ela fetch cheyalo Spring Security ki cheppali.

Ee example lo, manam `UserRepository` (idi oka Spring Data JPA repository anukondi) ni use chesi, database nunchi mana `User` entity ni load chesi, daanini manam mundu create chesina `CustomUserDetails` wrapper lo petti return chestam.

```java
// Snippet from: examples/CustomUserDetailsService.java

@Service // Idi oka Spring service bean ani cheptunnam.
public class CustomUserDetailsService implements UserDetailsService {

    // Mana UserRepository ni inject cheskuntunnam.
    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Ee method ni DaoAuthenticationProvider call chestundi.
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. UserRepository tho DB lo user kosam search cheddam.
        User user = userRepository.findByUsername(username)
                // 2. User lekapothe, exception throw cheddam. Idi important!
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));

        // 3. User dorikithe, daanini mana CustomUserDetails wrapper lo petti return cheddam.
        return new CustomUserDetails(user);
    }
}
```

For the full, commented code, check out these files:
*   **The service implementation:** [`./examples/CustomUserDetailsService.java`](./examples/CustomUserDetailsService.java)
*   **The JPA repository interface:** [`./examples/UserRepository.java`](./examples/UserRepository.java)

Anthe! Ippudu Spring Security ki mana database nunchi user ni ela load cheyalo telisipoyindi. The connection is made! 🤝

## Visualizing the `UserDetailsService` Flow 🖼️

Ee diagram, `DaoAuthenticationProvider` ki and `UserDetailsService` ki madhya unna relationship ni chupistundi.

```mermaid
graph TD
    A[DaoAuthenticationProvider] -- "Needs user details for 'john'" --> B[Your CustomUserDetailsService];

    subgraph B [CustomUserDetailsService]
        C[loadUserByUsername("john")];
        C --> D[UserRepository];
    end

    subgraph Database [🐘 PostgreSQL DB]
        D -- "SELECT * FROM users WHERE username='john'" --> E[User Record];
    end

    E --> D;
    D -- returns User entity --> C;
    C -- wraps User in --> F[new CustomUserDetails(user)];
    F -- returns UserDetails --> A;

    style Database fill:#f0f9ff,stroke:#333,stroke-width:2px
```

### Flow Breakdown:

1.  **Provider Asks:** `DaoAuthenticationProvider` ki 'john' ane user details kavali.
2.  **Service Searches:** Adi mana `CustomUserDetailsService` lo unna `loadUserByUsername` method ni call chestundi.
3.  **Repository Queries:** Mana service `UserRepository` ni use chesi database ni query chestundi.
4.  **DB Responds:** Database user record ni return chestundi.
5.  **Service Wraps:** Mana service aa record ni teeskuni, daanini `User` entity ga map chesi, aa entity ni `CustomUserDetails` object lo wrap chestundi.
6.  **Provider Receives:** Finally, aa `UserDetails` object `DaoAuthenticationProvider` ki return avutundi.

## Next Steps...

Super! Manam ippudu password ni `PasswordEncoder` tho hash cheyagalam. User ni `UserDetailsService` tho load cheyagalam. Ee rendu pieces ni kalipi, asalu authentication logic ni execute chesevade mana final hero: **`DaoAuthenticationProvider`**.

Mana next lesson lo, ee provider lopaliki velli, adi ee components anni ela use cheskuni, authentication puzzle ni solve chestundo chuddam! This is where it all comes together. Don't miss it! ✨