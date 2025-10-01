package com.alquiautos.alquiautos.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable() // Necesario para poder hacer POST desde Postman
            .authorizeHttpRequests(auth -> auth
                // 👇 Esta línea permite que cualquiera pueda registrarse
                .requestMatchers("/api/users/register", "/api/users/login",
                                "/api/vehicles/register", "/api/vehicles/available",
                                "/api/vehicles/*/availability", 
                                "/api/reservations/create").permitAll()

                // El resto de rutas sí necesita autenticación
                .anyRequest().authenticated()
            )
            .httpBasic(); // Seguimos usando Basic Auth
        return http.build();
    }
}