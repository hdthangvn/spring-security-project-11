package com.example.spring_security_project_11.config;

import org.springframework.security.core.userdetails.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(jsr250Enabled = true) // THẬT CHÚ Ý DÒNG NÀY, SEARCH LẠI NẾU KO HIỂU
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // Tách backend và frontend
        http.formLogin((fromLogin) -> fromLogin.loginProcessingUrl("/login"));

        http.authorizeHttpRequests(req -> req
                .requestMatchers("/api/v1/auth/login", "/api/v1/auth/register")
                .permitAll()
                // .requestMatchers("/v1/admin/normal").hasAnyRole("ADMIN", "USER")
                // .requestMatchers("/v1/admin/vip").hasRole("ADMIN")
                .anyRequest().authenticated());

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails admin = User.withDefaultPasswordEncoder()
                .username("admin")
                .password("123") // row
                // .roles("USER", "ADMIN")
                .authorities("ROLE_USER", "ROLE_ADMIN")
                .build();

        UserDetails user = User
                .withUsername("user")
                .password("{noop}222") // row
                // .roles("USER")
                .authorities("ROLE_USER")
                .build();

        return new InMemoryUserDetailsManager(admin, user);
    }

}
