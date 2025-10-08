## Chapter 1: Getting Started - Focused Diagram 🎯

Ee diagram, mana "Getting Started" chapter lo nerchukunna key concepts ni visually chupistundi. Spring Boot auto-configuration venaka em jarugutundo clear ga ardham avtundi.

```mermaid
graph TD
    subgraph Your_Application [Mana Spring Boot App]
        A["`pom.xml` or `build.gradle`"] --> B["`spring-boot-starter-security` dependency"];
    end

    subgraph Spring_Boot_Magic [Spring Boot Auto-Configuration ✨]
        B --> C{"`@EnableWebSecurity` is triggered"};
        C --> D["`DefaultSecurityConfig` (or similar) gets applied"];
        D --> E["Creates `InMemoryUserDetailsManager` Bean"];
        D --> F["Creates `SecurityFilterChain` Bean"];
    end

    subgraph Default_Security_Features [Resulting Security 💂‍♂️]
        E --> G["Default User ('user') & Random Password"];
        F --> H["All requests need authentication"];
        F --> I["Provides Form Login & HTTP Basic"];
    end

    subgraph Customization [Mana Custom Control 🛠️]
        J["Your `BasicSecurityConfig.java`"] -- overrides --> D;
        J --> K["Creates a custom `SecurityFilterChain` Bean"];
    end

    style Your_Application fill:#e6fffa,stroke:#333,stroke-width:2px
    style Spring_Boot_Magic fill:#fffbe6,stroke:#333,stroke-width:2px
    style Default_Security_Features fill:#f0f9ff,stroke:#333,stroke-width:2px
    style Customization fill:#f3e8ff,stroke:#333,stroke-width:2px
```

### Diagram Breakdown:

1.  **Mana Spring Boot App:** Anni start ayyedi `spring-boot-starter-security` dependency tho ne.
2.  **Spring Boot Magic:** Ee dependency add cheyagane, Spring Boot aatomatic ga `@EnableWebSecurity` ni trigger chesi, default beans (`InMemoryUserDetailsManager`, `SecurityFilterChain`) ni create chestundi.
3.  **Resulting Security:** Ee default beans valla manaki aatomatic ga oka user, password, and security rules (like login for all pages) vachestai.
4.  **Mana Custom Control:** Manam `BasicSecurityConfig.java` lanti custom configuration class create cheste, manam default behavior ni override chesi, manaki kavalsinattu `SecurityFilterChain` ni define cheskovachu.

I hope this visual helps! 😊