package com.betacom.origin.controllers;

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
import org.springframework.web.bind.annotation.RestController;

import com.betacom.origin.DTO.input.UserReq;
import com.betacom.origin.DTO.input.ValidationGroup;
import com.betacom.origin.DTO.output.UserRes;
import com.betacom.origin.services.interfaces.IUserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

	private final IUserService userService;
	
	@PostMapping
    public ResponseEntity<Void> create(@Validated(ValidationGroup.Create.class) @RequestBody UserReq req) throws Exception {
        log.debug("REST request to create user: {}", req);
        userService.create(req);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<UserRes>> list() {
        log.debug("REST request to list all users");
        return ResponseEntity.ok(userService.list());
    }

    @GetMapping("/listActive")
    public ResponseEntity<List<UserRes>> listActive() {
        log.debug("REST request to list active users");
        return ResponseEntity.ok(userService.listActive());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRes> getById(@PathVariable Integer id) throws Exception {
        log.debug("REST request to get user by id: {}", id);
        return ResponseEntity.ok(userService.getById(id));
    }

    @GetMapping("/username/{userName}")
    public ResponseEntity<UserRes> getByUserName(@PathVariable String userName) throws Exception {
        log.debug("REST request to get user by username: {}", userName);
        return ResponseEntity.ok(userService.getByUserName(userName));
    }

    @PutMapping
    public ResponseEntity<Void> update(@Validated(ValidationGroup.Update.class) @RequestBody UserReq req) throws Exception {
        log.debug("REST request to update user: {}", req);
        userService.update(req);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        log.debug("REST request to delete user: {}", id);
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
