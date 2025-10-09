# Spring Security - The Big Picture 🌍

Namaste! Ee diagram mana Spring Security architecture ki blueprint lantidi. Prathi chapter lo manam kottha concept nerchukunappudu, ee "Big Picture" ni update chestu untam. So, by the end, manaki complete architecture meeda oka solid understanding vastundi.

Let's start with what we know so far!

## Version 2: The Architecture View

Ee version lo, manam `SecurityFilterChain` ni explode chesi, lona unna `DelegatingFilterProxy` and `FilterChainProxy` ni chuddam. Mana architecture gurinchi ippudu manaki inka clear idea vachindi!

```mermaid
graph TD
    subgraph User_Side [Client (Browser/API)]
        A[User sends HTTP Request]
    end

    subgraph Server_Side [Our Spring Application]
        B[Servlet Container (like Tomcat)]
        C["`DelegatingFilterProxy`"]
        D["`FilterChainProxy` (The Master Controller)"]
        E["`SecurityFilterChain` (The list of actual filters)"]
        F[Application Logic (Controllers, Services)]
    end

    A --> B;
    B -- "contains" --> C;
    C -- "delegates to" --> D;
    D -- "selects correct chain" --> E;

    subgraph Inside_SecurityFilterChain [Inside the SecurityFilterChain]
        direction LR
        Filter1["CsrfFilter"]
        Filter2["..."]
        Filter3["UsernamePasswordAuthenticationFilter"]
        Filter4["..."]
        Filter5["AuthorizationFilter"]
    end

    E --> Filter1 --> Filter2 --> Filter3 --> Filter4 --> Filter5;
    Filter5 -- "Request is clean, pass it on" --> F;
    F --> B;
    B --> G[HTTP Response];

    style User_Side fill:#e6fffa,stroke:#333,stroke-width:2px
    style Server_Side fill:#fffbe6,stroke:#333,stroke-width:2px
    style Inside_SecurityFilterChain fill:#f3e8ff,stroke:#333,stroke-width:1px,stroke-dasharray: 5 5
```

### Explanation (Updated):

1.  **Client & Container:** User request ni pampistadu, container receive cheskuntundi. (Same as before).
2.  **DelegatingFilterProxy:** Request first container-level `DelegatingFilterProxy` ki veltundi.
3.  **FilterChainProxy:** Ee proxy, Spring Context lo unna `FilterChainProxy` bean ki request ni delegate chestundi.
4.  **SecurityFilterChain:** `FilterChainProxy` vachina request ki correct `SecurityFilterChain` ni select chestundi.
5.  **Filters Execution:** Aa chain lo unna security filters (e.g., `CsrfFilter`, `UsernamePasswordAuthenticationFilter`, `AuthorizationFilter`) okati tarvata okati execute avutai.
6.  **Application Logic:** Anni filters pass aythe, request finally mana application logic (`@Controller`) ki cherutundi.
7.  **Response:** Finally, response client ki veltundi.

Ippudu The Big Picture inka clear ga undi kada? Manam munduki velle koddi, ee picture ni inka detail ga chuddam. Stay curious! 🤔✨