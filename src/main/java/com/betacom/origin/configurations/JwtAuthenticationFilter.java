package com.betacom.origin.configurations;

import java.io.IOException;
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
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final IUserRepository userR;

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {

        return "POST".equals(request.getMethod()) &&
                (
                    (request.getContextPath() + "/api/auth/login")
                        .equals(request.getRequestURI())
                    ||
                    (request.getContextPath() + "/api/auth/register")
                        .equals(request.getRequestURI())
                );
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
            HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        String header = request.getHeader("Authorization");
        if (header == null) {
            chain.doFilter(request, response);
            return;
        }
        if (!header.regionMatches(true, 0, "Bearer ", 0, 7)) {
            unauthorized(response);
            return;
        }
        Integer userId;
        try {
            userId = jwtService.extractUserId(header.substring(7));
        } catch (JwtException | IllegalArgumentException e) {
            unauthorized(response);
            return;
        }
        User user = userR.findById(userId).orElse(null);
        if (user == null || !Boolean.TRUE.equals(user.getIsActive()) || user.getRole() == null) {
            unauthorized(response);
            return;
        }
        var authority = new SimpleGrantedAuthority("ROLE_" + user.getRole().name());
        var authentication = new UsernamePasswordAuthenticationToken(
                user.getId().toString(), null, List.of(authority));
        var context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);
        SecurityContextHolder.setContext(context);
        chain.doFilter(request, response);
    }

    private void unauthorized(HttpServletResponse response) {
        SecurityContextHolder.clearContext();
        response.setHeader("WWW-Authenticate", "Bearer error=\"invalid_token\"");
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    }
}