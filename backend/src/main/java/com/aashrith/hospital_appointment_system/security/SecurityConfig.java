package com.aashrith.hospital_appointment_system.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
        private final CustomUserDetailsService userDetailsService;
    private final JwtAuthenticationEntryPoint authenticationEntryPoint;

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {

        http

                .csrf(csrf -> csrf.disable())

                .cors(cors -> cors.configurationSource(request -> {

                    CorsConfiguration configuration =
                            new CorsConfiguration();

                    configuration.setAllowedOrigins(
                            List.of("*")
                    );

                    configuration.setAllowedMethods(
                            List.of(
                                    "GET",
                                    "POST",
                                    "PUT",
                                    "PATCH",
                                    "DELETE",
                                    "OPTIONS"
                            )
                    );

                    configuration.setAllowedHeaders(
                            List.of("*")
                    );

                    return configuration;

                }))

                .sessionManagement(session ->

                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )

                )

                .exceptionHandling(ex ->

                        ex.authenticationEntryPoint(
                                authenticationEntryPoint
                        )

                )

                .authorizeHttpRequests(auth ->

                        auth

                                .requestMatchers(

                                        "/api/auth/**",

                                        "/swagger-ui/**",

                                        "/swagger-ui.html",

                                        "/v3/api-docs/**",

                                        "/h2-console/**"

                                ).permitAll()

                                .requestMatchers(

                                        HttpMethod.GET,

                                        "/api/doctors/**"

                                ).permitAll()

                                .requestMatchers(

                                        HttpMethod.POST,

                                        "/api/appointments"

                                ).hasAnyRole(
                                        "PATIENT",
                                        "ADMIN"
                                )

                                .requestMatchers(

                                        "/api/admin/**"

                                ).hasRole("ADMIN")

                                .requestMatchers(

                                        "/api/appointments/**"

                                ).authenticated()

                                .anyRequest()

                                .authenticated()

                )

                .headers(headers ->

                        headers.frameOptions(

                                frame -> frame.disable()

                        )

                )
                .authenticationProvider(
        authenticationProvider()
)
                .addFilterBefore(

                        jwtAuthenticationFilter,

                        UsernamePasswordAuthenticationFilter.class

                );

        return http.build();

    }

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
        
    }
    
@Bean
public DaoAuthenticationProvider authenticationProvider() {

    DaoAuthenticationProvider provider =
            new DaoAuthenticationProvider();

    provider.setUserDetailsService(
            userDetailsService
    );

    provider.setPasswordEncoder(
            passwordEncoder()
    );

    return provider;

}

@Bean
public AuthenticationManager authenticationManager(
        AuthenticationConfiguration configuration
) throws Exception {

    return configuration.getAuthenticationManager();

}

    

}