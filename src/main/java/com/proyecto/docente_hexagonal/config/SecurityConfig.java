package com.proyecto.docente_hexagonal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            // Desactivar CSRF para poder usar Postman sin problemas
            .csrf(csrf -> csrf.disable())

            // TODAS las rutas son públicas (solo para entorno de desarrollo)
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll()
            )

            // Permitir que H2 se muestre en un iframe
            .headers(headers -> headers.frameOptions(frame -> frame.disable()));

        // No configuramos formLogin ni nada más, porque estamos abriendo todo
        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.withUsername("admin")
                .password("{noop}admin123") // {noop} = sin encriptar (solo para pruebas)
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user);
    }
}
