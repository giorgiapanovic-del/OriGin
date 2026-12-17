package com.betacom.origin.configurations;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.betacom.origin.repositories.IUserRepository;

import jakarta.servlet.DispatcherType;

@Configuration
public class SecurityConfig {

    @Bean
    PasswordEncoder getPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtService jwtService,
            IUserRepository userR,
            CorsConfigurationSource corsSource) throws Exception {

        http.cors(cors -> cors.configurationSource(corsSource))

            .csrf(AbstractHttpConfigurer::disable)
            .formLogin(AbstractHttpConfigurer::disable)
            .httpBasic(AbstractHttpConfigurer::disable)
            .logout(AbstractHttpConfigurer::disable)
            .requestCache(AbstractHttpConfigurer::disable)

            .sessionManagement(s ->
                s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            .exceptionHandling(e -> e
                .authenticationEntryPoint((req, res, ex) -> {
                    res.setHeader("WWW-Authenticate", "Bearer");
                    res.setStatus(401);
                })
                .accessDeniedHandler((req, res, ex) ->
                    res.setStatus(403)))

            .authorizeHttpRequests(a -> a

                // Error dispatch
                .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()

                // Swagger / OpenAPI - accesso pubblico
                .requestMatchers(
                    "/v3/api-docs/**",
                    "/swagger-ui/**",
                    "/swagger-ui.html"
                ).permitAll()

                // Authentication - accesso pubblico
                .requestMatchers(
                    HttpMethod.POST,
                    "/api/auth/login",
                    "/api/auth/register",
                    "/api/user"
                ).permitAll()

                // Public GET endpoints
                .requestMatchers(
                    HttpMethod.GET,
                    "/rest/Products/listActive",
                    "/rest/Products/listFeatured",
                    "/rest/Botanicals/listAvailable",
                    "/rest/Botanicals/listByCategory/**",
                    "/rest/Categories/listActive",
                    "/rest/Upload/getUrl",
                    "/images/**",
                    "/api/home"
                ).permitAll()

                // Custom Gins - USER e ADMIN
                .requestMatchers(
                    "/api/custom-gins",
                    "/api/custom-gins/**"
                ).hasAnyRole("USER", "ADMIN")

                // Catalog management - ADMIN only
                .requestMatchers(
                    "/rest/Products/*",
                    "/rest/Botanicals/*",
                    "/rest/Categories/*",
                    "/rest/ProductBotanicals/*",
                    "/rest/Upload/*"
                ).hasRole("ADMIN")

                // User management - ADMIN only
                .requestMatchers(
                    "/api/user",
                    "/api/user/*",
                    "/api/addresses/*",
                    "/api/carts/*",
                    "/api/orders/*"
                ).hasRole("ADMIN")

                // Payments disabled
                .requestMatchers(
                    "/api/payments",
                    "/api/payments/**"
                ).denyAll()

                // All remaining endpoints denied
                .anyRequest().denyAll()
            )

            .addFilterBefore(
                new JwtAuthenticationFilter(jwtService, userR),
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }

    @Bean
    CorsConfigurationSource corsConfigurationSource(
            @Value("${origin.cors.allowed-origin}") String origin) {

        CorsConfiguration config = new CorsConfiguration();

        config.setAllowedOrigins(List.of(origin));
        config.setAllowedMethods(List.of(
            "GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"
        ));
        config.setAllowedHeaders(List.of(
            "Authorization", "Content-Type"
        ));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source =
            new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", config);

        return source;
    }
}
