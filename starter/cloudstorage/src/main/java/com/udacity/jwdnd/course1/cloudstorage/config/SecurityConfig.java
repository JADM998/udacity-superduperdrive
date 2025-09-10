package com.udacity.jwdnd.course1.cloudstorage.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

import com.udacity.jwdnd.course1.cloudstorage.services.AuthenticationService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final AuthenticationService authenticationService;

    public SecurityConfig(
        AuthenticationService authenticationService
    ){
        this.authenticationService = authenticationService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        return http
            .csrf(AbstractHttpConfigurer::disable)
            .formLogin(httpForm -> {
                httpForm.loginPage("/login").permitAll();
                //Fix for login redirect to /error?continue in devtools.
                httpForm.defaultSuccessUrl("/home", true);
            })
            .authorizeHttpRequests(registry -> {
                registry.requestMatchers("/login?logout","/signup", "/css/**", "/js/**", "/favicon.ico").permitAll();
                
                registry.anyRequest().authenticated();
            })
            .authenticationProvider(authenticationService)
            //Fix for double login at /logout
            .logout(logout -> logout
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .clearAuthentication(true))
            .build();
    }
}
