## Chapter 2: Architecture - Focused Diagram 🎯

Ee diagram, mana Architecture chapter lo nerchukunna key components (the proxies and chains) arasındaki relationship ni visually chupistundi.

```mermaid
graph TD
    subgraph Servlet_Container [Servlet Container (e.g., Tomcat)]
        A[Incoming HTTP Request] --> B["`DelegatingFilterProxy` (Registered with container)"];
    end

    subgraph Spring_Context [Spring Application Context (Beans live here)]
        C["`FilterChainProxy` (A Spring Bean, aka 'springSecurityFilterChain')"];
        D["`SecurityFilterChain` 1 (for /api/**)"];
        E["`SecurityFilterChain` 2 (for other URLs /**)"];
    end

    B -- "Delegates to the bean named 'springSecurityFilterChain' -->" C;

    C -- "Request URL is /api/users" --> D;
    C -- "Request URL is /home" --> E;

    subgraph SecurityFilterChain_1 [Inside SecurityFilterChain 1]
        D1["BearerTokenAuthenticationFilter"];
        D2["AuthorizationFilter"];
    end

    subgraph SecurityFilterChain_2 [Inside SecurityFilterChain 2]
        E1["CsrfFilter"];
        E2["UsernamePasswordAuthenticationFilter"];
        E3["AuthorizationFilter"];
    end

    D --> D1 --> D2;
    E --> E1 --> E2 --> E3;


    style Servlet_Container fill:#f0f9ff,stroke:#333,stroke-width:2px
    style Spring_Context fill:#fffbe6,stroke:#333,stroke-width:2px
    style SecurityFilterChain_1 fill:#e6fffa,stroke:#333,stroke-width:1px,stroke-dasharray: 5 5
    style SecurityFilterChain_2 fill:#e6fffa,stroke:#333,stroke-width:1px,stroke-dasharray: 5 5
```

### Diagram Breakdown:

1.  **Request Enters:** Request first `DelegatingFilterProxy` ni hit chestundi, endukante adi container level lo register ayyi undi.
2.  **Delegation:** `DelegatingFilterProxy` oka bridge la pani chesi, request ni Spring Context lo unna `FilterChainProxy` bean ki pass chestundi.
3.  **Traffic Control:** `FilterChainProxy` vachina request URL ni chusi, daaniki correct `SecurityFilterChain` ni select chestundi. For example, `/api/users` vaste, adi `SecurityFilterChain 1` ni select chestundi.
4.  **Filter Execution:** Select chesina `SecurityFilterChain` lo unna filters (e.g., `BearerTokenAuthenticationFilter`) order lo execute avutai. Prathi chain ki daani sontha set of filters undochu.

Ee flow ardham aythe, Spring Security architecture meeda manaki grip vachinatte! 💪