package org.agastya.api

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.config.Customizer

@Configuration
class SecurityConfig {
    @Bean fun filterChain(http:HttpSecurity):SecurityFilterChain = http
        .csrf { it.disable() } // configure CSRF when browser-auth sessions are introduced
        .authorizeHttpRequests { it.anyRequest().permitAll() }
        .httpBasic(Customizer.withDefaults())
        .build()
}
