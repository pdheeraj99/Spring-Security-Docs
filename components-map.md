# Component Map for Username/Password Authentication

Namaste, friend! 🙏 Ee file mana "Username/Password Authentication" topic ki blueprint lantidi. Ee section lo manam chusina prathi important `Class`, `Interface`, and `Annotation` ni ikkada list chesam. We will use this map to build our "Default Way" and "Custom Way" projects.

---

## 1. Core Interfaces (The Contracts)

Ee interfaces, Spring Security antha ela pani cheyalo define chese core contracts (niyamalu).

| Interface | Purpose (Pani) |
| --- | --- |
| `Authentication` | Represents the currently authenticated user. `SecurityContext` lo store avutundi. |
| `AuthenticationManager` | Authentication request ni process cheyadaniki main entry point. |
| `AuthenticationProvider` | Asalu authentication logic ni perform chestundi (e.g., `DaoAuthenticationProvider`). |
| `UserDetailsService` | User details ni data source (DB, LDAP, etc.) nunchi load cheyadaniki. |
| `UserDetails` | Mana application user model ki and Spring Security ki madhya bridge. |
| `PasswordEncoder` | Passwords ni securely encode cheyadaniki and verify cheyadaniki. |
| `CredentialsContainer` | Sensitive credentials (like password) ni authentication tarvata clear cheyadaniki. |
| `GrantedAuthority` | User ki unna permissions (roles) ni represent chestundi (e.g., 'ROLE_ADMIN'). |
| `AuthenticationEntryPoint` | Unauthenticated user protected resource ni access cheste, authentication process ni start chestundi (e.g., login page ki redirect cheyadam). |
| `AuthenticationSuccessHandler` | Successful login tarvata em cheyalo define chestundi (e.g., redirect to home page). |
| `AuthenticationFailureHandler` | Failed login tarvata em cheyalo define chestundi (e.g., redirect to /login?error). |
| `SessionAuthenticationStrategy` | New login ayinappudu session management logic ni handle chestundi (e.g., session fixation protection). |

## 2. Key Classes (The Implementations)

Ee classes, paina cheppina interfaces ki Spring Security provide chese default implementations.

| Class | Implements/Extends | Purpose (Pani) |
| --- | --- | --- |
| `ProviderManager` | `AuthenticationManager` | The default `AuthenticationManager`. It delegates to a list of `AuthenticationProvider`s. |
| `DaoAuthenticationProvider` | `AuthenticationProvider` | The workhorse. `UserDetailsService` and `PasswordEncoder` ni use chesi password ni validate chestundi. |
| `UsernamePasswordAuthenticationToken`| `Authentication` | Represents the username/password provided by the user. |
| `User` | `UserDetails` | A basic, concrete implementation of `UserDetails`. |
| `InMemoryUserDetailsManager` | `UserDetailsService` | Stores user details in memory. Great for demos. |
| `JdbcUserDetailsManager` | `UserDetailsService` | Stores user details in a JDBC data source. |
| `DelegatingPasswordEncoder` | `PasswordEncoder` | A smart encoder that delegates to other encoders based on a prefix like `{bcrypt}`. |
| `BCryptPasswordEncoder` | `PasswordEncoder` | A strong, widely-used password hashing algorithm. |
| `LoginUrlAuthenticationEntryPoint`| `AuthenticationEntryPoint` | Redirects the user to a login page. |
| `SimpleUrlAuthenticationSuccessHandler`| `AuthenticationSuccessHandler`| Redirects to a specific URL after successful login. |
| `SimpleUrlAuthenticationFailureHandler`| `AuthenticationFailureHandler`| Redirects to a specific URL after a failed login. |
| `UsernamePasswordAuthenticationFilter`| `AbstractAuthenticationProcessingFilter` | Login form nunchi username/password ni extract chesi, authentication process ni start chestundi. |
| `BasicAuthenticationFilter` | `OncePerRequestFilter` | HTTP Basic authentication header ni process chestundi. |
| `ExceptionTranslationFilter` | `GenericFilterBean` | Catches security exceptions and delegates to the correct entry point or handler. |

## 3. Core Annotations (The Magic Words)

Ee annotations, mana configuration ni easy cheyadaniki use avutai.

| Annotation | Purpose (Pani) |
| --- | --- |
| `@EnableWebSecurity` | Enables Spring Security's web security support and provides the default configuration. |
| `@Configuration` | Marks a class as a source of bean definitions. |
| `@Bean` | Declares that a method produces a bean to be managed by the Spring container. |
| `@RestController` | A convenience annotation that combines `@Controller` and `@ResponseBody`. |
| `@PostMapping` | Maps HTTP POST requests onto specific handler methods. |
| `@Autowired` | Marks a constructor, field, or setter method to be autowired by Spring's dependency injection facilities. |

---

Ee map tho, manam ippudu "Default Way" and "Custom Way" projects ni build cheyadaniki ready ga unnam! 🚀