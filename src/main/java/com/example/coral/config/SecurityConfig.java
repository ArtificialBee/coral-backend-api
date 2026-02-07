package com.example.coral.config;

import com.example.coral.entity.UserRole;
import com.example.coral.security.JwtAuthentacionFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthentacionFilter jwtAuthentacionFilter;
    private static final String PRODUCTS_URL = "/api/v1/products";

    public SecurityConfig(JwtAuthentacionFilter jwtAuthentacionFilter) {
        this.jwtAuthentacionFilter = jwtAuthentacionFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf->csrf.disable())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/v1/auth/**", PRODUCTS_URL ,PRODUCTS_URL +"/**").permitAll()
                        .requestMatchers("/admin/**").hasAnyRole(UserRole.ADMIN.name(), UserRole.SUPER_ADMIN.name())
                        .requestMatchers("/admin/settings").hasRole(UserRole.SUPER_ADMIN.name())
                        .anyRequest().authenticated()
                );

        http.addFilterBefore(jwtAuthentacionFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}
