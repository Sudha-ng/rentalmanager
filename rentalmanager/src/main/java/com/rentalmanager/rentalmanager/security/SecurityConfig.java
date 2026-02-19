package com.rentalmanager.rentalmanager.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .cors(Customizer.withDefaults())

                // API style (no sessions)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth
                        // ✅ allow home/health/error publicly
                        .requestMatchers("/", "/health", "/error").permitAll()

                        // ✅ allow auth endpoints publicly
                        .requestMatchers("/api/auth/**").permitAll()

                        // TEMP allow expenses while building
                        .requestMatchers("/api/expenses/**").permitAll()

                        // everything else must be authenticated
                        .anyRequest().authenticated()
                )

                // ✅ disable HTML login page redirects
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable());

        return http.build();
    }
}
