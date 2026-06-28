package com.contabilidad.billing.config;

import com.contabilidad.billing.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, JwtAuthenticationFilter jwtFilter) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // Endpoints de consulta/actualización internos (usados por accounting-service)
                        .requestMatchers(HttpMethod.GET, "/api/facturas")
                        .hasAnyRole("ADMIN", "CONTADOR", "USUARIO", "INTERNAL")
                        .requestMatchers(HttpMethod.GET, "/api/facturas/{id}")
                        .hasAnyRole("ADMIN", "CONTADOR", "USUARIO", "INTERNAL")
                        .requestMatchers(HttpMethod.GET, "/api/facturas/{id}/descargar")
                        .hasAnyRole("ADMIN", "CONTADOR", "USUARIO", "INTERNAL")
                        .requestMatchers(HttpMethod.PUT, "/api/facturas/{id}/estado")
                        .hasAnyRole("ADMIN", "CONTADOR", "INTERNAL")
                        .requestMatchers("/actuator/prometheus", "/actuator/health", "/actuator/metrics").permitAll()
                        // El resto requiere autenticación
                        .requestMatchers(HttpMethod.POST, "/api/facturas/generar").authenticated()
                        .anyRequest().authenticated())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}