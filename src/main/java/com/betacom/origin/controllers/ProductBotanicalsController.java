  package com.betacom.origin.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.betacom.origin.DTO.input.ProductBotanicalsReq;
import com.betacom.origin.DTO.input.ValidationGroup;
import com.betacom.origin.DTO.output.ProductBotanicalsRes;
import com.betacom.origin.DTO.output.ResponseRes;
import com.betacom.origin.services.interfaces.IProductBotanicalsService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/rest/ProductBotanicals")
public class ProductBotanicalsController {

    private final IProductBotanicalsService productBotanicalsService;

    @GetMapping("/list")
    public ResponseEntity<List<ProductBotanicalsRes>> getAll() {
        log.info("Richiesta ricezione di tutte le associazioni prodotto-botanica");

        return ResponseEntity.ok(productBotanicalsService.list());
    }

    @GetMapping("/listByProduct/{productId}")
    public ResponseEntity<List<ProductBotanicalsRes>> listByProduct(
            @PathVariable Integer productId) {

        log.info("Richiesta botaniche del prodotto con ID: {}", productId);

        return ResponseEntity.ok(productBotanicalsService.listByProduct(productId));
    }

    @GetMapping("/listByBotanical/{botanicalId}")
    public ResponseEntity<List<ProductBotanicalsRes>> listByBotanical(
            @PathVariable Integer botanicalId) {

        log.info("Richiesta prodotti associati alla botanica con ID: {}", botanicalId);

        return ResponseEntity.ok(productBotanicalsService.listByBotanical(botanicalId));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ProductBotanicalsRes> getById(@PathVariable Integer id) throws Exception {
        log.info("Richiesta associazione con ID: {}", id);

        return ResponseEntity.ok(productBotanicalsService.getById(id));
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseRes> create(
            @Validated(ValidationGroup.Create.class) @RequestBody ProductBotanicalsReq request) throws Exception {

        log.info("Creazione associazione prodotto-botanica: prodotto {}, botanica {}",
                request.getProductId(), request.getBotanicalId());

        productBotanicalsService.create(request);

        ResponseRes response = ResponseRes.builder()
                .msg("Associazione prodotto-botanica creata correttamente")
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/update")
    public ResponseEntity<ResponseRes> update(
            @Validated(ValidationGroup.Update.class) @RequestBody ProductBotanicalsReq request) throws Exception {

        log.info("Aggiornamento associazione prodotto-botanica con ID: {}", request.getId());

        productBotanicalsService.update(request);

        ResponseRes response = ResponseRes.builder()
                .msg("Associazione prodotto-botanica aggiornata correttamente")
                .build();

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseRes> delete(@PathVariable Integer id) throws Exception {
        log.info("Eliminazione associazione prodotto-botanica con ID: {}", id);

        productBotanicalsService.delete(id);

        ResponseRes response = ResponseRes.builder()
                .msg("Associazione prodotto-botanica eliminata correttamente")
                .build();

        return ResponseEntity.ok(response);
    }
}