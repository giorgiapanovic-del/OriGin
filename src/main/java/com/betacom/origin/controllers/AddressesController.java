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

import com.betacom.origin.DTO.input.AddressesReq;
import com.betacom.origin.DTO.input.ValidationGroup;
import com.betacom.origin.DTO.output.AddressesRes;
import com.betacom.origin.services.interfaces.IAddressesService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/addresses")
@RequiredArgsConstructor
public class AddressesController {

    private final IAddressesService addressesService;

    @PostMapping
    public ResponseEntity<Void> create(@Validated(ValidationGroup.Create.class) @RequestBody AddressesReq req) throws Exception {
        log.debug("REST request to create address: {}", req);
        addressesService.create(req);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/user/{userId}")
    public  ResponseEntity<List<AddressesRes>> getByUserId(@PathVariable Integer userId) throws Exception {
        log.debug("REST request to list addresses for user id: {}",userId);
        return ResponseEntity.ok(addressesService.listByUserId(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AddressesRes> getById(@PathVariable Integer id) throws Exception {
        log.debug("REST request to get address by id {}", id);
        return ResponseEntity.ok(addressesService.getById(id));
    }

    @PutMapping
    public ResponseEntity<Void> update(@Validated(ValidationGroup.Update.class) @RequestBody AddressesReq req) throws Exception {
        log.debug("REST request to update address: {}", req);
        addressesService.update(req);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<AddressesRes>> list() {
        log.debug("REST request to list all addresses");
        return ResponseEntity.ok(addressesService.list());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        log.debug("REST request to delete address: {}", id);
        addressesService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
