package com.betacom.origin.configurations;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.betacom.origin.models.User;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private final SecretKey signingKey;
    private final long expiration;
    private final String issuer;
    private final JwtParser parser;

    public JwtService(
            @Value("${jwt.secret:}") String secret,
            @Value("${jwt.expiration}") long expiration,
            @Value("${jwt.issuer}") String issuer,
            @Value("${jwt.generate-on-startup:false}")
            boolean generateOnStartup) {

        if (expiration <= 0 || issuer.isBlank()) {
            throw new IllegalArgumentException(
                "Invalid JWT configuration");
        }

        // Use the configured key if available
        if (!secret.isBlank()) {

            byte[] bytes = Decoders.BASE64.decode(secret);

            if (bytes.length != 32) {
                throw new IllegalArgumentException(
                    "HS256 requires a 32-byte configured key");
            }

            this.signingKey = Keys.hmacShaKeyFor(bytes);

        // Automatically generate a key in development
        } else if (generateOnStartup) {

            this.signingKey =
                    Jwts.SIG.HS256.key().build();

        } else {

            throw new IllegalStateException(
                "JWT_SECRET is required outside development");
        }

        this.expiration = expiration;
        this.issuer = issuer;

        this.parser = Jwts.parser()
                .verifyWith(signingKey)
                .requireIssuer(issuer)
                .requireAudience("origin-api")
                .build();
        
//        this.parser = Jwts.parser()
//                .verifyWith(signingKey)
//                .requireIssuer(issuer)
//                .requireAudience("origin-api")
//                .sig()
//                    .clear()
//                    .add(Jwts.SIG.HS256)
//                    .and()
//                .build();
    }

    // Generate JWT access token
    public String generateToken(User user) {

        Date now = new Date();

        return Jwts.builder()
                .subject(user.getId().toString())
                .issuer(issuer)
                .audience().add("origin-api").and()
                .claim("userName", user.getUserName())
                .claim("role", user.getRole().name())
                .issuedAt(now)
                .expiration(
                    new Date(now.getTime() + expiration))
                .signWith(signingKey, Jwts.SIG.HS256)
                .compact();
    }

    // Verify token and extract user ID
    public Integer extractUserId(String token) {

        Claims claims = parser
                .parseSignedClaims(token)
                .getPayload();

        if (claims.getExpiration() == null
                || claims.getSubject() == null) {

            throw new IllegalArgumentException(
                "Missing required JWT claims");
        }

        Integer userId =
                Integer.valueOf(claims.getSubject());

        if (userId <= 0) {
            throw new IllegalArgumentException(
                "Invalid user ID");
        }

        return userId;
    }

    // Validate JWT
    public boolean isTokenValid(String token) {

        try {
            extractUserId(token);
            return true;

        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}