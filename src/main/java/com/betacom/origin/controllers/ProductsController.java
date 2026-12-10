package com.betacom.origin.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.betacom.origin.DTO.input.ProductsReq;
import com.betacom.origin.DTO.input.ValidationGroup;
import com.betacom.origin.DTO.output.ProductsRes;
import com.betacom.origin.DTO.output.ResponseRes;
import com.betacom.origin.services.interfaces.IProductsService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/rest/Products")
public class ProductsController {

    private final IProductsService productsService;

    @GetMapping("/list")
    public ResponseEntity<List<ProductsRes>> getAll() {
        log.info("Richiesta ricezione di tutti i prodotti");

        return ResponseEntity.ok(productsService.list());
    }

    @GetMapping("/listActive")
    public ResponseEntity<List<ProductsRes>> listActive() {
        log.info("Richiesta ricezione dei prodotti attivi");

        return ResponseEntity.ok(productsService.listActive());
    }

    @GetMapping("/listFeatured")
    public ResponseEntity<List<ProductsRes>> listFeatured() {
        log.info("Richiesta ricezione dei prodotti in evidenza");

        return ResponseEntity.ok(productsService.listFeatured());
    }

    @GetMapping("/listByProductType")
    public ResponseEntity<List<ProductsRes>> listByProductType(
            @RequestParam String productType) {

        log.info("Richiesta prodotti per tipologia: {}", productType);

        return ResponseEntity.ok(productsService.listByProductType(productType));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ProductsRes> getById(@PathVariable Integer id) throws Exception {
        log.info("Richiesta prodotto con ID: {}", id);

        return ResponseEntity.ok(productsService.getById(id));
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseRes> create(
            @Validated(ValidationGroup.Create.class) @RequestBody ProductsReq request) throws Exception {

        log.info("Creazione prodotto: {}", request.getName());

        productsService.create(request);

        ResponseRes response = ResponseRes.builder()
                .msg("Prodotto creato correttamente")
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/update")
    public ResponseEntity<ResponseRes> update(
            @Validated(ValidationGroup.Update.class) @RequestBody ProductsReq request) throws Exception {

        log.info("Aggiornamento prodotto con ID: {}", request.getId());

        productsService.update(request);

        ResponseRes response = ResponseRes.builder()
                .msg("Prodotto aggiornato correttamente")
                .build();

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseRes> delete(@PathVariable Integer id) throws Exception {
        log.info("Eliminazione prodotto con ID: {}", id);

        productsService.delete(id);

        ResponseRes response = ResponseRes.builder()
                .msg("Prodotto eliminato correttamente")
                .build();

        return ResponseEntity.ok(response);
    }
}