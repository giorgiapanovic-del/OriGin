
package com.betacom.origin.controllers;

import java.security.Principal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.betacom.origin.DTO.input.CustomGinReq;
import com.betacom.origin.DTO.input.ValidationGroup;
import com.betacom.origin.DTO.output.CustomGinRes;
import com.betacom.origin.models.User;
import com.betacom.origin.repositories.IUserRepository;
import com.betacom.origin.services.interfaces.ICustomGinService;

import jakarta.validation.groups.Default;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/custom-gins")
@RequiredArgsConstructor
public class CustomGinController {

    private final ICustomGinService customGinService;
    private final IUserRepository userR;

    @PostMapping
    public ResponseEntity<Void> create(
            @Validated({
                Default.class,
                ValidationGroup.Create.class
            })
            @RequestBody CustomGinReq req,
            Principal principal) throws Exception {

        Integer userId = getAuthenticatedUserId(principal);

        log.debug("REST request to create custom gin for user: {}",
                userId);

        customGinService.create(userId, req);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(
            @PathVariable Integer id,
            @Validated({
                Default.class,
                ValidationGroup.Update.class
            })
            @RequestBody CustomGinReq req,
            Principal principal) throws Exception {

        Integer userId = getAuthenticatedUserId(principal);

        log.debug("REST request to update custom gin: {}", id);

        customGinService.update(id, userId, req);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Integer id,
            Principal principal) throws Exception {

        Integer userId = getAuthenticatedUserId(principal);

        log.debug("REST request to delete custom gin: {}", id);

        customGinService.delete(id, userId);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomGinRes> getById(
            @PathVariable Integer id,
            Principal principal) throws Exception {

        Integer userId = getAuthenticatedUserId(principal);

        log.debug("REST request to get custom gin by id: {}", id);

        return ResponseEntity.ok(
                customGinService.getById(id, userId));
    }

    @GetMapping
    public ResponseEntity<List<CustomGinRes>> listByUser(
            @RequestParam(required = false) String status,
            Principal principal) {

        Integer userId = getAuthenticatedUserId(principal);

        log.debug("REST request to list custom gins for user: {}",
                userId);

        if (status == null || status.isBlank()) {

            return ResponseEntity.ok(
                    customGinService.listByUser(userId));
        }

        return ResponseEntity.ok(
                customGinService.listByUserAndStatus(
                        userId, status));
    }

    private Integer getAuthenticatedUserId(Principal principal) {

        if (principal == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Authentication required");
        }

        User user = userR.findByUserName(principal.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Authenticated user not found"));

        if (!Boolean.TRUE.equals(user.getIsActive())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "User is not active");
        }

        return user.getId();
    }
}
