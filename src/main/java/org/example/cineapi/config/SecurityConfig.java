package org.example.cineapi.config;

import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain (HttpSecurity http)  throws Exception {
        return http
            //desativar o CSRF =
            //cross-site request forgery
            //proteção entre sites logados
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/v3/api-docs/**", "/swagger-ui/**").permitAll()
                        .requestMatchers("/filmes").permitAll()
                        .requestMatchers("/filmes/buscar").permitAll()
                        .anyRequest().authenticated()
                )
    }
}
