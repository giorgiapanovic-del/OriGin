package com.betacom.origin.services.implementations;

import java.nio.charset.StandardCharsets;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.betacom.origin.DTO.input.LoginReq;
import com.betacom.origin.DTO.input.RegisterReq;
import com.betacom.origin.DTO.output.AuthRes;
import com.betacom.origin.configurations.JwtService;
import com.betacom.origin.enums.Roles;
import com.betacom.origin.models.User;
import com.betacom.origin.repositories.IUserRepository;
import com.betacom.origin.services.interfaces.IAuthService;

@Service
public class AuthImpl implements IAuthService {
    private final IUserRepository userR;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final String dummyHash;

    public AuthImpl(IUserRepository userR, PasswordEncoder passwordEncoder,
                    JwtService jwtService) {
        this.userR = userR;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.dummyHash = passwordEncoder.encode(UUID.randomUUID().toString());
    }

    @Override
    public AuthRes login(LoginReq req) {
        if (req.getPassword() == null ||
                req.getPassword().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw invalidCredentials();
        }
        User user = userR.findByUserName(req.getUserName()).orElse(null);
        String hash = user == null ? dummyHash : user.getPassword();
        boolean valid = passwordEncoder.matches(req.getPassword(), hash);
        if (user == null || !valid || !Boolean.TRUE.equals(user.getIsActive())
                || user.getRole() == null) {
            throw invalidCredentials();
        }
        AuthRes res = new AuthRes();
        res.setAccessToken(jwtService.generateToken(user));
        res.setTokenType("Bearer");
        res.setUserName(user.getUserName());
        res.setRole(user.getRole().name());
        return res;
    }
    
    @Override
    public AuthRes register(RegisterReq req) {

        // Controllo lunghezza password in byte
        if (req.getPassword().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid password");
        }

        // Controllo username duplicato
        if (userR.existsByUserName(req.getUserName())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Username already exists");
        }

        // Controllo email duplicata
        if (userR.existsByEmail(req.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already exists");
        }

        // Creazione nuovo utente
        User user = new User();

        user.setUserName(req.getUserName());
        user.setEmail(req.getEmail());
        user.setFirstName(req.getFirstName());
        user.setLastName(req.getLastName());
        user.setBirthDate(req.getBirthDate());

        // Password criptata
        user.setPassword(passwordEncoder.encode(req.getPassword()));

        // Valori gestiti dal backend
        user.setRole(Roles.USER);
        user.setIsActive(true);

        // Salvataggio database
        userR.save(user);

        // Generazione risposta
        AuthRes res = new AuthRes();

        res.setAccessToken(jwtService.generateToken(user));
        res.setTokenType("Bearer");
        res.setUserName(user.getUserName());
        res.setRole(user.getRole().name());

        return res;
    }

    private ResponseStatusException invalidCredentials() {
        return new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
    }
}