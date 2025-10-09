# Lesson 2.2: `UserDetails` - The User's ID Card 💳

Namaste, friend! 🙏 Last lesson lo manam passwords ni ela securely store cheyalo nerchukunnam. Ippudu, asalu "user" ante Spring Security ki ela telustundo chuddam. Daaniki samadhanam (answer) ye ee **`UserDetails`** interface.

## What is `UserDetails`? 🤔

Simple ga cheppalante, `UserDetails` anedi Spring Security lokaంలో (in the world of Spring Security) mana user yokka identity card lantidi. Adi mana application user ki and Spring Security ki madhya unna oka bridge (varadhi).

`UserDetailsService` (manam next lesson lo chuddam) mana database nunchi user information ni thechi, daanini ee `UserDetails` object roopamlo (form lo) `DaoAuthenticationProvider` ki istundi.

The `UserDetails` interface defines a contract with some essential methods:

*   `getAuthorities()`: Ee user ki emem permissions (roles) unnai? (e.g., `ROLE_USER`, `ROLE_ADMIN`).
*   `getPassword()`: User yokka hashed password (DB nunchi vachindi).
*   `getUsername()`: User yokka username.
*   `isAccountNonExpired()`: Ee user account expire ayyinda?
*   `isAccountNonLocked()`: Ee user account lock chesara?
*   `isCredentialsNonExpired()`: Ee user password expire ayyinda?
*   `isEnabled()`: Ee user enabled ga unnada leda?

Ee methods anni `DaoAuthenticationProvider` ki user correct oh kada ani verify cheyadaniki avasaram.

## Creating a Custom `UserDetails` 🧑‍💻

Real-world applications lo, manam `User` ane mana sontha domain model (JPA entity) create cheskuntam. Kani Spring Security ki mana `User` entity gurinchi telidu. So, manam mana `User` entity ni `UserDetails` interface tho adapt cheyali.

Idi cheyadaniki rendu common ways unnai:
1.  Mana `User` entity direct ga `UserDetails` interface ni implement cheyadam.
2.  `User` entity ni wrap chestu, `CustomUserDetails` ane kottha class create cheyadam. (This is often cleaner!)

Ee lesson lo manam **Option 2** chuddam, endukante adi separation of concerns ni maintain chestundi.

```java
// Snippet from: examples/CustomUserDetails.java

// Manam mana sontha UserDetails implementation create chestunnam.
// Idi mana application's User object ni wrap chestundi.
public class CustomUserDetails implements UserDetails {

    private final User user; // Mana JPA User entity

    public CustomUserDetails(User user) {
        this.user = user;
    }

    @Override
    public String getUsername() {
        return user.getUsername(); // Delegate to our User object
    }

    @Override
    public String getPassword() {
        return user.getPassword(); // Delegate to our User object
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Mana User object lo unna roles ni "ROLE_" prefix tho
        // SimpleGrantedAuthority objects ga marchi istunnam.
        return user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName()))
                .collect(Collectors.toSet());
    }

    // Vere methods (isAccountNonExpired, etc.) kuda manam
    // mana User object lo unna fields batti implement cheyali.
    // For now, let's assume they are always true.
}
```

For the full, commented code, check out these files:
*   **The custom implementation:** [`./examples/CustomUserDetails.java`](./examples/CustomUserDetails.java)
*   **The domain model:** [`./examples/User.java`](./examples/User.java)

## `CredentialsContainer` - For Extra Security! 🛡️

`UserDetails` object lo password lanti sensitive information untundi kada. Authentication process aipoyaka, aa password ni memory lo nunchi clear cheyadam chala manchi practice.

Daanikosame `CredentialsContainer` ane interface undi. Daantlo `eraseCredentials()` ane okka method untundi.

Manam mana `CustomUserDetails` class ni `CredentialsContainer` tho implement chesi, `eraseCredentials()` method lo password ni `null` cheseyali.

```java
// Snippet from: examples/CustomUserDetails.java

public class CustomUserDetails implements UserDetails, CredentialsContainer {

    // ... vere code antha same ...

    @Override
    public void eraseCredentials() {
        // Authentication aipogane, ProviderManager ee method ni call chesi,
        // password ni memory nunchi clear chestundi.
        // NOTE: Mana original `user` object lo password untundi,
        // kani ee `UserDetails` wrapper object lo matram clear avutundi.
        // So the SecurityContext lo unna principal lo password undadu.
    }
}
```
Spring Security's `ProviderManager` is smart enough to call this method automatically after a successful authentication. We don't need to do anything extra!

## Visualizing the `UserDetails` Bridge 🌉

Ee diagram `UserDetails` ela bridge la pani chestundo chupistundi.

```mermaid
graph TD
    subgraph Your_Application_Domain
        A["`User` Entity (JPA/Domain Model)"];
        A -- "has username, password, roles" --> B;
    end

    subgraph Spring_Security_World
        C["`UserDetails` Interface"];
        C -- "defines getUsername(), getPassword(), getAuthorities()" --> D;
    end

    E["`CustomUserDetails` (Adapter/Wrapper Class)"] -- implements --> C;
    E -- wraps --> A;

    F["`DaoAuthenticationProvider`"] -- "understands and uses" --> C;
    G["Your Application Code"] -- "works with" --> A;

    style Your_Application_Domain fill:#e6fffa,stroke:#333,stroke-width:2px
    style Spring_Security_World fill:#fffbe6,stroke:#333,stroke-width:2px
```

## Next Steps...

Great! Ippudu manaki `UserDetails` ante ento, adi ela create cheyalo telisindi. Kani ee `UserDetails` object ni evaru create chestaru? Ekkada nunchi load chestaru?

Ee prashnalaki samadhanam, mana next lesson lo undi: **`UserDetailsService`**. Get ready to meet the data access object of Spring Security! 😉