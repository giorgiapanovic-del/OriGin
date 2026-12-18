
package com.betacom.origin.controllers;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import com.betacom.origin.DTO.input.LoginReq;
import com.betacom.origin.DTO.input.RegisterReq;
import com.betacom.origin.DTO.output.AuthRes;
import com.betacom.origin.models.User;
import com.betacom.origin.repositories.IUserRepository;
import com.betacom.origin.services.interfaces.IAuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final IAuthService authService;
    private final IUserRepository userRepository;

    @Value("${jwt.expiration}")
    private long expiration;

    @Value("${jwt.cookie-secure:false}")
    private boolean secureCookie;

    @Value("${jwt.cookie-same-site:Lax}")
    private String sameSite;

    // CREAZIONE COOKIE JWT
    private ResponseCookie createCookie(String token) {

        return ResponseCookie.from("ACCESS_TOKEN", token)
                .httpOnly(true)
                .secure(secureCookie)
                .sameSite(sameSite)
                .path("/")
                .maxAge(Duration.ofMillis(expiration))
                .build();
    }

    // ELIMINAZIONE COOKIE JWT
    private ResponseCookie deleteCookie() {

        return ResponseCookie.from("ACCESS_TOKEN", "")
                .httpOnly(true)
                .secure(secureCookie)
                .sameSite(sameSite)
                .path("/")
                .maxAge(Duration.ZERO)
                .build();
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<AuthRes> login(
            @Valid @RequestBody LoginReq req) {

        AuthRes response = authService.login(req);

        String token = response.getAccessToken();

        response.setAccessToken(null);

        return ResponseEntity.ok()
                .header(
                    HttpHeaders.SET_COOKIE,
                    createCookie(token).toString()
                )
                .cacheControl(CacheControl.noStore())
                .body(response);
    }

    // REGISTER
    @PostMapping("/register")
    public ResponseEntity<AuthRes> register(
            @Valid @RequestBody RegisterReq req) {

        AuthRes response = authService.register(req);

        // Non effettua login automatico
        response.setAccessToken(null);

        return ResponseEntity.status(HttpStatus.CREATED)
                .cacheControl(CacheControl.noStore())
                .body(response);
    }

    // RECUPERO UTENTE AUTENTICATO
    @GetMapping("/me")
    public ResponseEntity<AuthRes> me(
            Authentication authentication) {

        if (authentication == null) {
            return ResponseEntity.status(
                    HttpStatus.UNAUTHORIZED
            ).build();
        }

        Integer userId = Integer.valueOf(
                authentication.getName()
        );

        User user = userRepository.findById(userId)
                .orElseThrow();

        AuthRes response = new AuthRes();

        response.setUserName(user.getUserName());
        response.setRole(user.getRole().name());
        response.setTokenType("Cookie");

        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(response);
    }

    // INIZIALIZZAZIONE CSRF
    @GetMapping("/csrf")
    public ResponseEntity<Void> csrf(CsrfToken csrfToken) {

        csrfToken.getToken();

        return ResponseEntity.noContent()
                .cacheControl(CacheControl.noStore())
                .build();
    }

    // LOGOUT
    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {

        return ResponseEntity.noContent()
                .header(
                    HttpHeaders.SET_COOKIE,
                    deleteCookie().toString()
                )
                .cacheControl(CacheControl.noStore())
                .build();
    }
}
