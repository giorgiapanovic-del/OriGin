package com.betacom.origin.controllers;

import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.betacom.origin.DTO.input.LoginReq;
import com.betacom.origin.DTO.input.RegisterReq;
import com.betacom.origin.DTO.output.AuthRes;
import com.betacom.origin.services.interfaces.IAuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final IAuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthRes> login(@Valid @RequestBody LoginReq req) {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore())
                .body(authService.login(req));
    }
    
    @PostMapping("/register")
    public ResponseEntity<AuthRes> register(
            @Valid @RequestBody RegisterReq req) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .cacheControl(CacheControl.noStore())
                .body(authService.register(req));
    }
}