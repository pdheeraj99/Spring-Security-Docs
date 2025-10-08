package com.example.securitytutorial;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

/**
 * Mana custom security configuration class. Friend, ikkada manam Spring Security ni
 * manaki istam vachinattu customize cheskuntam. Let's rock it! 🤘
 */
@Configuration // Idi oka configuration class ani Spring ki cheptundi. Ante, ikkada manam beans define cheyochu.
@EnableWebSecurity // Ee annotation tho manam Spring Security web features ni enable chestunnam. Idi main switch on chesinattu!
public class BasicSecurityConfig {

    /**
     * Ee method oka SecurityFilterChain bean ni create chestundi.
     * Asalaina magic antha ikkade jarugutundi. ✨
     *
     * @param http HttpSecurity object, deenitho manam security rules define chestam.
     * @return oka build chesina SecurityFilterChain object.
     * @throws Exception ఏదైనా exception vaste, handle cheyadaniki.
     */
    @Bean // Ee method return chese object ni Spring manage cheyali ani cheptunnam (oka bean la).
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        // http object tho manam security rules ni configure cheyadam start chestam.
        // Idi oka builder pattern la pani chestundi, ante manam chain lo methods call cheskuntu vellachu.
        http
            // authorizeHttpRequests anedi manam URL based security rules define cheyadaniki use chestam.
            .authorizeHttpRequests(authorize -> authorize
                // anyRequest() ante "prathi (every) incoming request" ani artham.
                // .authenticated() ante aa request ki compulsory ga authentication undali ani artham.
                // So, ee line cheptundi: "Hey Spring Security, Ee application lo ye URL ni access cheyalanna, user login ayyi undali."
                .anyRequest().authenticated()
            )
            // .formLogin() anedi form-based authentication ni enable chestundi.
            // withDefaults() ante, Spring Security provide chese default login page ni use chesko ani cheptunnam.
            // Manam isthe, custom login page kuda set cheyochu, adi tarvata chuddam. 😉
            .formLogin(withDefaults());

        // Finally, http.build() call chesi, manam configure chesina HttpSecurity object nunchi
        // oka SecurityFilterChain object ni create chesi return chestunnam.
        return http.build();
    }
}