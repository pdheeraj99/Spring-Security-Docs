# Spring Security - The Big Picture 🌍

Namaste! Ee diagram mana Spring Security architecture ki blueprint lantidi. Prathi chapter lo manam kottha concept nerchukunappudu, ee "Big Picture" ni update chestu untam. So, by the end, manaki complete architecture meeda oka solid understanding vastundi.

Let's start with what we know so far!

## Version 1: The Initial View

Ee version lo, manam just request-response flow and security filter chain ni matrame chuddam.

```mermaid
graph TD
    subgraph User_Side [Client (Browser/API)]
        A[User sends HTTP Request]
    end

    subgraph Server_Side [Our Spring Application]
        B[Servlet Container (like Tomcat)]
        C["`SecurityFilterChain` (The Guard) 💂‍♂️"]
        D[Application Logic (Controllers, Services)]
    end

    A --> B;
    B --> C;
    C -- "Request is checked here" --> D;
    D --> B;
    B --> E[HTTP Response];

    style User_Side fill:#e6fffa,stroke:#333,stroke-width:2px
    style Server_Side fill:#fffbe6,stroke:#333,stroke-width:2px
```

### Explanation:

1.  **Client:** User mana application ki oka HTTP request pampistadu.
2.  **Servlet Container:** Ee request ni mana server (e.g., Tomcat) receive cheskuntundi.
3.  **SecurityFilterChain:** Application logic ki velle mundu, ee request `SecurityFilterChain` daggiriki veltundi. Ikkada antha security checking (authentication, authorization) jarugutundi. Ippatiki, manam `SecurityFilterChain` ni oka single box la chustunnam, kani daani lona chala filters untai. Manam mundu mundu chapters lo daani gurinchi nerchukundam.
4.  **Application Logic:** Security checks pass aythe, request mana `@RestController` or `@Controller` ki veltundi.
5.  **HTTP Response:** Finally, a response client ki tirigi veltundi.

That's it for now! Manam Architecture chapter ki vellinappudu, ee `SecurityFilterChain` ni explode chesi, lona emem undi anedi chuddam. Stay curious! 🤔✨