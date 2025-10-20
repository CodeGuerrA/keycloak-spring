package com.ruralisproject.ruralis_app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@EnableMethodSecurity
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // desativa CSRF para permitir POST via frontend simples (ex: Angular/React)
                .csrf(csrf -> csrf.disable())

                // configura autorização de requisições
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/users/**").permitAll()           // endpoints públicos (ex: cadastro)
                        .requestMatchers("/api/protected/**").authenticated() // endpoints protegidos
                        .anyRequest().permitAll()                          // libera o restante
                )

                // habilita JWT como mecanismo de autenticação para endpoints protegidos
                .oauth2ResourceServer(oauth2 -> oauth2.jwt());

        return http.build();
    }
}
