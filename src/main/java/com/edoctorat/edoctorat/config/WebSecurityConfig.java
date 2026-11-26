package com.edoctorat.edoctorat.config;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class WebSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
            ObjectProvider<ClientRegistrationRepository> clients) throws Exception {
        http.authorizeHttpRequests(requests -> requests
                .requestMatchers("/", "/home", "/index.html").permitAll()
                .anyRequest().authenticated())
            .formLogin(form -> form.defaultSuccessUrl("/hello").permitAll())
            .logout(logout -> logout.permitAll());

        if (clients.getIfAvailable() != null) {
            http.oauth2Login(login -> login.defaultSuccessUrl("/hello").permitAll());
        }

        return http.build();
    }
}
