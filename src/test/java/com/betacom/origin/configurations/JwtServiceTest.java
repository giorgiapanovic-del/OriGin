package com.betacom.origin.configurations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Base64;
import java.util.Date;
import java.util.Optional;

import javax.crypto.SecretKey;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;

import com.betacom.origin.enums.Roles;
import com.betacom.origin.models.User;
import com.betacom.origin.repositories.IUserRepository;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletResponse;

public class JwtServiceTest {

    // Chiave valida da 32 byte codificata in Base64
    private static final String VALID_BASE64_SECRET =
            Base64.getEncoder().encodeToString("01234567890123456789012345678901".getBytes());

    @AfterEach
    void clearSecurityContext() {
        SecurityContextHolder.clearContext();
    }

    // ==================== TEST SU JwtService ====================

    @Test
    public void jwtServiceConstructorValidationTests() {
        // expiration <= 0
        assertThrows(IllegalArgumentException.class,
                () -> new JwtService("", 0, "OriGin", true));

        // issuer vuoto
        assertThrows(IllegalArgumentException.class,
                () -> new JwtService("", 60000, "   ", true));

        // secret presente ma non lungo 32 byte
        String shortSecret = Base64.getEncoder().encodeToString("short".getBytes());
        assertThrows(IllegalArgumentException.class,
                () -> new JwtService(shortSecret, 60000, "OriGin", false));

        // secret vuoto e generateOnStartup = false
        assertThrows(IllegalStateException.class,
                () -> new JwtService("", 60000, "OriGin", false));

        // secret valido Base64 32 byte
        JwtService configuredService = new JwtService(VALID_BASE64_SECRET, 60000, "OriGin", false);
        assertNotNull(configuredService);
    }

    @Test
    public void jwtServiceTokenLifecycleAndEdgeCasesTests() {
        JwtService jwtService = new JwtService(VALID_BASE64_SECRET, 60000, "OriGin", false);

        User user = new User();
        user.setId(42);
        user.setUserName("mario");
        user.setRole(Roles.USER);

        String token = jwtService.generateToken(user);
        assertTrue(jwtService.isTokenValid(token));
        assertEquals(42, jwtService.extractUserId(token));

        // Token invalido/malformato
        assertFalse(jwtService.isTokenValid("not.a.valid.jwt"));

        // Token con subject <= 0
        User invalidIdUser = new User();
        invalidIdUser.setId(0);
        invalidIdUser.setUserName("zero");
        invalidIdUser.setRole(Roles.USER);
        String zeroIdToken = jwtService.generateToken(invalidIdUser);
        assertFalse(jwtService.isTokenValid(zeroIdToken));

        // Token valido nella firma ma privo di expiration / subject
        SecretKey key = Keys.hmacShaKeyFor("01234567890123456789012345678901".getBytes());
        String missingClaimsToken = Jwts.builder()
                .issuer("OriGin")
                .audience().add("origin-api").and()
                .issuedAt(new Date())
                .signWith(key, Jwts.SIG.HS256)
                .compact();
        assertFalse(jwtService.isTokenValid(missingClaimsToken));
    }

    // ==================== TEST SU JwtAuthenticationFilter ====================

    @Test
    public void filterShouldNotFilterAuthEndpointsTests() throws Exception {
        JwtService jwtService = new JwtService(VALID_BASE64_SECRET, 60000, "OriGin", false);
        IUserRepository userR = mock(IUserRepository.class);
        JwtAuthenticationFilter filter = new JwtAuthenticationFilter(jwtService, userR);

        MockHttpServletRequest loginReq = new MockHttpServletRequest("POST", "/api/auth/login");
        assertTrue(filter.shouldNotFilter(loginReq));

        MockHttpServletRequest registerReq = new MockHttpServletRequest("POST", "/api/auth/register");
        assertTrue(filter.shouldNotFilter(registerReq));

        MockHttpServletRequest getLoginReq = new MockHttpServletRequest("GET", "/api/auth/login");
        assertFalse(filter.shouldNotFilter(getLoginReq));

        MockHttpServletRequest otherReq = new MockHttpServletRequest("POST", "/api/products");
        assertFalse(filter.shouldNotFilter(otherReq));
    }

    @Test
    public void filterExecutionPathsTests() throws Exception {
        JwtService jwtService = new JwtService(VALID_BASE64_SECRET, 60000, "OriGin", false);
        IUserRepository userR = mock(IUserRepository.class);
        JwtAuthenticationFilter filter = new JwtAuthenticationFilter(jwtService, userR);

        // 1. Nessun header Authorization -> prosegue senza autenticazione
        MockHttpServletRequest noHeaderReq = new MockHttpServletRequest("GET", "/api/products");
        MockHttpServletResponse noHeaderRes = new MockHttpServletResponse();
        filter.doFilter(noHeaderReq, noHeaderRes, new MockFilterChain());
        assertNull(SecurityContextHolder.getContext().getAuthentication());

        // 2. Header senza "Bearer " -> 401
        MockHttpServletRequest badPrefixReq = new MockHttpServletRequest("GET", "/api/products");
        badPrefixReq.addHeader("Authorization", "Basic abc12345");
        MockHttpServletResponse badPrefixRes = new MockHttpServletResponse();
        filter.doFilter(badPrefixReq, badPrefixRes, new MockFilterChain());
        assertEquals(HttpServletResponse.SC_UNAUTHORIZED, badPrefixRes.getStatus());

        // 3. Token JWT malformato -> 401
        MockHttpServletRequest invalidJwtReq = new MockHttpServletRequest("GET", "/api/products");
        invalidJwtReq.addHeader("Authorization", "Bearer invalid.jwt.token");
        MockHttpServletResponse invalidJwtRes = new MockHttpServletResponse();
        filter.doFilter(invalidJwtReq, invalidJwtRes, new MockFilterChain());
        assertEquals(HttpServletResponse.SC_UNAUTHORIZED, invalidJwtRes.getStatus());

        User user = new User();
        user.setId(10);
        user.setUserName("luigi");
        user.setRole(Roles.ADMIN);
        user.setIsActive(true);
        String validToken = jwtService.generateToken(user);

        // 4. Utente non trovato sul DB -> 401
        when(userR.findById(10)).thenReturn(Optional.empty());
        MockHttpServletRequest notFoundReq = new MockHttpServletRequest("GET", "/api/products");
        notFoundReq.addHeader("Authorization", "Bearer " + validToken);
        MockHttpServletResponse notFoundRes = new MockHttpServletResponse();
        filter.doFilter(notFoundReq, notFoundRes, new MockFilterChain());
        assertEquals(HttpServletResponse.SC_UNAUTHORIZED, notFoundRes.getStatus());

        // 5. Utente disattivato -> 401
        user.setIsActive(false);
        when(userR.findById(10)).thenReturn(Optional.of(user));
        MockHttpServletRequest inactiveReq = new MockHttpServletRequest("GET", "/api/products");
        inactiveReq.addHeader("Authorization", "Bearer " + validToken);
        MockHttpServletResponse inactiveRes = new MockHttpServletResponse();
        filter.doFilter(inactiveReq, inactiveRes, new MockFilterChain());
        assertEquals(HttpServletResponse.SC_UNAUTHORIZED, inactiveRes.getStatus());

        // 6. Utente senza ruolo -> 401
        user.setIsActive(true);
        user.setRole(null);
        MockHttpServletRequest noRoleReq = new MockHttpServletRequest("GET", "/api/products");
        noRoleReq.addHeader("Authorization", "Bearer " + validToken);
        MockHttpServletResponse noRoleRes = new MockHttpServletResponse();
        filter.doFilter(noRoleReq, noRoleRes, new MockFilterChain());
        assertEquals(HttpServletResponse.SC_UNAUTHORIZED, noRoleRes.getStatus());

        // 7. Utente attivo e valido -> autenticato nel SecurityContext!
        user.setRole(Roles.ADMIN);
        MockHttpServletRequest validReq = new MockHttpServletRequest("GET", "/api/products");
        validReq.addHeader("Authorization", "Bearer " + validToken);
        MockHttpServletResponse validRes = new MockHttpServletResponse();
        filter.doFilter(validReq, validRes, new MockFilterChain());
        assertEquals(HttpServletResponse.SC_OK, validRes.getStatus());
        assertNotNull(SecurityContextHolder.getContext().getAuthentication());
        assertEquals("10", SecurityContextHolder.getContext().getAuthentication().getName());
    }
}