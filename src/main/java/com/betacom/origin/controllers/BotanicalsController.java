package com.betacom.origin.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.betacom.origin.DTO.input.BotanicalsReq;
import com.betacom.origin.DTO.input.ValidationGroup;
import com.betacom.origin.DTO.output.BotanicalsRes;
import com.betacom.origin.DTO.output.ResponseRes;
import com.betacom.origin.services.interfaces.IBotanicalsService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/rest/Botanicals")
public class BotanicalsController {

    private final IBotanicalsService botanicalsService;

    @GetMapping("/list")
    public ResponseEntity<List<BotanicalsRes>> getAll() {
        log.info("Richiesta ricezione di tutte le botaniche");

        return ResponseEntity.ok(botanicalsService.list());
    }

    @GetMapping("/listAvailable")
    public ResponseEntity<List<BotanicalsRes>> listAvailable() {
        log.info("Richiesta ricezione delle botaniche disponibili");

        return ResponseEntity.ok(botanicalsService.listAvailable());
    }

    @GetMapping("/listByCategory/{categoryId}")
    public ResponseEntity<List<BotanicalsRes>> listByCategory(
            @PathVariable Integer categoryId) {

        log.info("Richiesta botaniche per categoria con ID: {}", categoryId);

        return ResponseEntity.ok(botanicalsService.listByCategory(categoryId));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<BotanicalsRes> getById(@PathVariable Integer id) throws Exception {
        log.info("Richiesta botanica con ID: {}", id);

        return ResponseEntity.ok(botanicalsService.getById(id));
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseRes> create(
            @Validated(ValidationGroup.Create.class) @RequestBody BotanicalsReq request) throws Exception {

        log.info("Creazione botanica: {}", request.getName());

        botanicalsService.create(request);

        ResponseRes response = ResponseRes.builder()
                .msg("Botanica creata correttamente")
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/update")
    public ResponseEntity<ResponseRes> update(
            @Validated(ValidationGroup.Update.class) @RequestBody BotanicalsReq request) throws Exception {

        log.info("Aggiornamento botanica con ID: {}", request.getId());

        botanicalsService.update(request);

        ResponseRes response = ResponseRes.builder()
                .msg("Botanica aggiornata correttamente")
                .build();

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseRes> delete(@PathVariable Integer id) throws Exception {
        log.info("Eliminazione botanica con ID: {}", id);

        botanicalsService.delete(id);

        ResponseRes response = ResponseRes.builder()
                .msg("Botanica eliminata correttamente")
                .build();

        return ResponseEntity.ok(response);
    }
}