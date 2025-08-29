package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Desativa CSRF para facilitar testes com Postman
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/**").permitAll() // Liberta os endpoints de autenticação
                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults()); // Usa basic auth por defeito (podes mudar para JWT mais tarde)

        return http.build();
    }
}
