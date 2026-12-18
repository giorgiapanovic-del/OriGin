
package com.betacom.origin.configurations;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import com.betacom.origin.models.User;
import com.betacom.origin.repositories.IUserRepository;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final IUserRepository userR;

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {

        String path = request.getServletPath();
        String method = request.getMethod();

        // Endpoint pubblici di autenticazione
        if ("POST".equals(method)) {
            return path.equals("/api/auth/login")
                    || path.equals("/api/auth/register")
                    || path.equals("/api/auth/logout");
        }

        // Endpoint pubblico per inizializzazione CSRF
        if ("GET".equals(method)) {
            return path.equals("/api/auth/csrf");
        }

        return false;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain)
            throws ServletException, IOException {

        // Recupero JWT dal cookie
        String token = getAccessToken(request);

        // Se non esiste un token, prosegue.
        // Spring Security gestirà l'eventuale richiesta non autenticata.
        if (token == null || token.isBlank()) {
            chain.doFilter(request, response);
            return;
        }

        try {

            // Estrazione ID utente dal JWT
            Integer userId = jwtService.extractUserId(token);

            if (userId == null) {
                unauthorized(response);
                return;
            }

            // Recupero utente dal database
            User user = userR.findById(userId).orElse(null);

            if (user == null
                    || !Boolean.TRUE.equals(user.getIsActive())
                    || user.getRole() == null) {

                unauthorized(response);
                return;
            }

            // Creazione autorità
            SimpleGrantedAuthority authority =
                    new SimpleGrantedAuthority(
                            "ROLE_" + user.getRole().name()
                    );

            // Creazione autenticazione
            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(
                            user.getId().toString(),
                            null,
                            List.of(authority)
                    );

            // Impostazione SecurityContext
            var context =
                    SecurityContextHolder.createEmptyContext();

            context.setAuthentication(authentication);

            SecurityContextHolder.setContext(context);

            // Prosegue con la richiesta
            chain.doFilter(request, response);

        } catch (JwtException | IllegalArgumentException e) {

            unauthorized(response);

        } catch (Exception e) {

            SecurityContextHolder.clearContext();

            throw e;
        }
    }

    // Recupera il cookie ACCESS_TOKEN
    private String getAccessToken(HttpServletRequest request) {

        Cookie[] cookies = request.getCookies();

        if (cookies == null) {
            return null;
        }

        return Arrays.stream(cookies)
                .filter(cookie ->
                        "ACCESS_TOKEN".equals(cookie.getName())
                )
                .map(Cookie::getValue)
                .filter(value ->
                        value != null && !value.isBlank()
                )
                .findFirst()
                .orElse(null);
    }

    // Gestione token non valido
    private void unauthorized(HttpServletResponse response)
            throws IOException {

        SecurityContextHolder.clearContext();

        response.setStatus(
                HttpServletResponse.SC_UNAUTHORIZED
        );
    }
}
