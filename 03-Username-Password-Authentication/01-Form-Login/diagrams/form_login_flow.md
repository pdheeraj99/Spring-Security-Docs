# Form Login Flow - The Complete Visual Story 🎬

Ee diagram manam `README.md` lo discuss chesina rendu parts (Redirection and Authentication) ni kalipi, complete Form Login flow ni visually represent chestundi.

```mermaid
graph TD
    subgraph "Part 1: The Redirection Flow"
        A[User requests /private] --> B[AuthorizationFilter];
        B -- Access Denied! --> C[ExceptionTranslationFilter];
        C -- Start Authentication --> D[LoginUrlAuthenticationEntryPoint];
        D -- Sends 302 Redirect --> E[Browser];
        E -- Requests /login --> F[Your @Controller];
        F -- Renders HTML --> G[Login Page is shown to User];
    end

    subgraph "Part 2: The Authentication Flow"
        H[User submits credentials to POST /login] --> I[UsernamePasswordAuthenticationFilter];
        I -- Creates AuthenticationToken --> J[AuthenticationManager];
        J -- Delegates to --> K[DaoAuthenticationProvider];
        K -- Uses --> L[UserDetailsService];
        K -- Uses --> M[PasswordEncoder];
        K --> N{Authentication Success?};
        N -- Yes --> O[SuccessHandler: Redirects to /private];
        N -- No --> P[FailureHandler: Redirects to /login?error];
    end

    style "Part 1: The Redirection Flow" fill:#e6fffa,stroke:#333,stroke-width:2px
    style "Part 2: The Authentication Flow" fill:#fffbe6,stroke:#333,stroke-width:2px
```

### How to Read the Diagram:

*   **Part 1 (Top half):** Ee section, user login cheyyakapothe emavtundo chupistundi. Request ela block avtundi, and user ela login page ki redirect avutado clear ga chupistundi.
*   **Part 2 (Bottom half):** Ee section, user credentials submit chesaka em jarugutundo chupistundi. `AuthenticationManager` and `DaoAuthenticationProvider` lanti components ela pani chestayo, and success or failure batti user ni ela redirect chestayo chupistundi.

Ee visual reference tho, form login venaka unna process antha meeku inka clear ga ardham avutundi anukuntunna! 😊