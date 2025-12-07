package com.taskflow.auth_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable()) // for now, we’re building APIs + simple form
                .authorizeHttpRequests(auth -> auth
                        // allow unauthenticated access to auth page + login/signup endpoints + static assets
                        .requestMatchers(
                                "/auth",            // GET auth page
                                "/auth/login",      // POST login
                                "/auth/signup",     // POST signup
                                "/css/**", "/js/**", "/images/**"
                        ).permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/auth")           // <- your custom login page
                        .loginProcessingUrl("/auth/login") // must match form action for login
                        .defaultSuccessUrl("/home", true)  // where to go after successful login (change later)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/auth?logout")
                );

        return http.build();
    }
}

