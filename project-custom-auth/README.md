# Project 2: The "Custom" Way - Becoming the Magician! 🪄

Namaste, friend! 🙏 Welcome to our second, and most important, project. "The Magic Show" lo manam Spring Security aatomatic ga ela pani chestundo chusam. Ippudu, manam aa magic venaka unna secrets ni nerchukuni, **maname magician la marutunnam!**

Ee project yokka goal okate: **"How do we take complete control of the authentication process by manually configuring every important component?"**

This is where true mastery begins. Let's build it, piece by piece. 🛠️

---

## What are we building? (Mana Use Case)

Manam oka simple web application build chestunnam, kani ee saari manaki full control kavali:

*   Manaki oka public home page (`/`) undali, adi evaraina chudochu.
*   Manaki oka private page (`/private`) undali, adi login ayina vallu matrame chudali.
*   Manaki mana sontha, custom-designed login page (`/login`) kavali.
*   Login successful ayyaka, user ni `/private` page ki pampali.
*   Logout ayyaka, user ni malli login page ki, oka "You have been logged out" message tho pampali.
*   Users ni and passwords ni maname define cheyali.

## The Three Pillars of Our Custom Configuration

Mana `SecurityConfig.java` file lo, manam moodu mukhyaమైన (three main) pillars ni build chesam. Ee moodu beans ye mana custom setup ki aatma (soul).

### Pillar 1: `PasswordEncoder` Bean

```java
@Bean
public PasswordEncoder passwordEncoder() {
    return PasswordEncoderFactories.createDelegatingPasswordEncoder();
}
```
**What it does:** Manam Spring ki explicitly cheptunnam, "Hey, password hashing kosam, `DelegatingPasswordEncoder` ni use chey. Idi non-negotiable."

### Pillar 2: `UserDetailsService` Bean

```java
@Bean
public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
    UserDetails user = User.builder()...build();
    UserDetails admin = User.builder()...build();
    return new InMemoryUserDetailsManager(user, admin);
}
```
**What it does:** Manam Spring ki cheptunnam, "User details kosam ekkadiko vellaku. Nene isthunna. Ikkada `user` and `admin` ane iddaru unnaru." Real project lo, ikkada mana custom database logic untundi.

### Pillar 3: `SecurityFilterChain` Bean

```java
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
        .authorizeHttpRequests(...) // Rulebook
        .formLogin(...)           // Custom Login Page
        .logout(...);             // Custom Logout Behavior
    return http.build();
}
```
**What it does:** Idi mana security ki "Rulebook". Ekkada manam prathi rule ni rasam:
*   `/` and `/login` public.
*   Anni vere pages private.
*   Login page `/login` lo undi.
*   Successful login tarvata `/private` ki vellu.
*   Logout tarvata `/login?logout` ki vellu.

## How to Run Our Custom Application 🚀

1.  **Open your terminal** and navigate to the `project-custom-auth` directory.
2.  **Run the Maven command:**
    ```bash
    ./mvnw spring-boot:run
    ```
    **(Note: Ee saari console lo generated password radu, endukante maname users ni define chesam!)**

## Let's Test Our Custom Security! 🧪

1.  **Go to `http://localhost:8080/`**. Meeru public home page ni chustaru. No login required. Perfect!
2.  **Click the "Go to Private Page" link** (or go to `http://localhost:8080/private`).
3.  **BOOM!** 💥 Ippudu meeru default login page ki kakunda, mana beautiful, custom-designed login page ki redirect avutaru. Our rule is working!
4.  **Try to login** with the credentials we created in `SecurityConfig.java`:
    *   **Username:** `user`
    *   **Password:** `password`
5.  Click "Log In".
6.  **Success!** Ippudu meeru `/private` page ki redirect avutaru. Mana `defaultSuccessUrl` rule kuda pani chestondi!
7.  Ippudu logout avadaniki try cheyandi (oka direct URL undadu, kani Spring Security aatomatic ga `POST /logout` endpoint ni create chestundi).

## Visualizing Our Custom Flow 🧠

Default flow ki, ee custom flow ki madhya theda chudandi. Ikkada prathi component manam define chesinde.

```mermaid
graph TD
    A[User requests /private] --> B[SecurityFilterChain (Our Bean!)];

    subgraph B
        B -- "Rule: /private is authenticated()" --> C{User Authenticated?};
    end

    C -- No --> D[formLogin().loginPage("/login") is triggered];
    D -- Redirects to --> E[GET /login];
    E --> F[Our CustomAuthApplication @Controller];
    F -- Renders --> G[Our custom login.html];

    G -- "User submits form to POST /login" --> H[UsernamePasswordAuthenticationFilter];
    H -- "Uses our beans" --> I[DaoAuthenticationProvider];
    I -- "Uses our" --> J[InMemoryUserDetailsManager];
    I -- "Uses our" --> K[DelegatingPasswordEncoder];

    I -- "Auth Success" --> L[formLogin().defaultSuccessUrl("/private") is triggered];
    L -- Redirects to --> M[/private page];
```

## The Final Lesson: Default vs. Custom - When to Use What?

Ippudu manam rendu projects chusam. The big question is: eppudu edi vadali?

*   **Use the "Default Way" when:**
    *   You are building a very simple application or a quick prototype.
    *   The default login page is good enough for you.
    *   You just need basic security without any special rules.
    *   **The Goal:** Quick and simple security.

*   **Use the "Custom Way" when:**
    *   You are building any real-world, production application.
    *   You need a custom login page with your company's branding.
    *   You need to load users from a database or a different source.
    *   You have complex authorization rules (e.g., some URLs for ADMINs, some for USERs).
    *   **The Goal:** Full control and flexibility.

## Congratulations, Master Magician! 🏆

You did it! You have not only seen the magic, but you have also learned how to perform it. You now understand the core components of Spring Security authentication and, most importantly, you know how to switch from the "easy magic" to "full manual control."

This knowledge is your superpower. Go build secure applications! 🎉