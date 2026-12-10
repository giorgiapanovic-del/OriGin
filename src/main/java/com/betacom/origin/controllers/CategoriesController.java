package com.betacom.origin.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.betacom.origin.DTO.input.CategoriesReq;
import com.betacom.origin.DTO.input.ValidationGroup;
import com.betacom.origin.DTO.output.CategoriesRes;
import com.betacom.origin.DTO.output.ResponseRes;
import com.betacom.origin.services.interfaces.ICategoriesService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/rest/Categories")
public class CategoriesController {

    private final ICategoriesService categoriesService;

    @GetMapping("/list")
    public ResponseEntity<List<CategoriesReq>> getAll() {
        log.info("Richiesta ricezione di tutte le categorie");

        return ResponseEntity.ok(categoriesService.list());
    }

    @GetMapping("/listActive")
    public ResponseEntity<List<CategoriesReq>> listActive() {
        log.info("Richiesta ricezione delle categorie attive");

        return ResponseEntity.ok(categoriesService.listActive());
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<CategoriesRes> getById(@PathVariable Integer id) throws Exception {
        log.info("Richiesta categoria con ID: {}", id);

        return ResponseEntity.ok(categoriesService.getById(id));
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseRes> create(
            @Validated(ValidationGroup.Create.class) @RequestBody CategoriesReq request) throws Exception {

        log.info("Creazione categoria: {}", request.getName());

        categoriesService.create(request);

        ResponseRes response = ResponseRes.builder()
                .msg("Categoria creata correttamente")
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/update")
    public ResponseEntity<ResponseRes> update(
            @Validated(ValidationGroup.Update.class) @RequestBody CategoriesReq request) throws Exception {

        log.info("Aggiornamento categoria con ID: {}", request.getId());

        categoriesService.update(request);

        ResponseRes response = ResponseRes.builder()
                .msg("Categoria aggiornata correttamente")
                .build();

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseRes> delete(@PathVariable Integer id) throws Exception {
        log.info("Eliminazione categoria con ID: {}", id);

        categoriesService.delete(id);

        ResponseRes response = ResponseRes.builder()
                .msg("Categoria eliminata correttamente")
                .build();

        return ResponseEntity.ok(response);
    }
}