package com.example.spring_security_project_11.config;

import org.springframework.security.core.userdetails.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails admin = User.withDefaultPasswordEncoder()
                .username("admin")
                .password("123") // row
                // .roles("USER", "ADMIN")
                .authorities("ROLE_USER", "ROLE_ADMIN", "ORDER_READ", "ORDER_WRITE")
                .build();

        UserDetails user = User
                .withUsername("user")
                .password("{noop}222") // row
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(admin, user);
    }

}
