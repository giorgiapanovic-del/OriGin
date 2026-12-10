package com.betacom.origin.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.betacom.origin.DTO.input.PaymentsReq;
import com.betacom.origin.DTO.input.ValidationGroup;
import com.betacom.origin.DTO.output.PaymentsRes;
import com.betacom.origin.services.interfaces.IPaymentsService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentsController {

    private final IPaymentsService paymentsService;

    @PostMapping
    public ResponseEntity<PaymentsRes> create(@Validated(ValidationGroup.Create.class) @RequestBody PaymentsReq req)
            throws Exception {
        log.debug("REST request to create payment: {}", req);
        PaymentsRes created = paymentsService.createPayment(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentsRes> getById(@PathVariable Integer id) throws Exception {
        log.debug("REST request to get payment by id: {}", id);
        return ResponseEntity.ok(paymentsService.getById(id));
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<PaymentsRes> getByOrderId(@PathVariable Integer orderId) throws Exception {
        log.debug("REST request to get payment by order id: {}", orderId);
        return ResponseEntity.ok(paymentsService.getByOrderId(orderId));
    }

    @GetMapping("/transaction/{transactionId}")
    public ResponseEntity<PaymentsRes> getByTransactionId(@PathVariable String transactionId) throws Exception {
        log.debug("REST request to get payment by transaction id: {}", transactionId);
        return ResponseEntity.ok(paymentsService.getByTransactionId(transactionId));
    }

    @GetMapping
    public ResponseEntity<List<PaymentsRes>> listAll() {
        log.debug("REST request to list all payments");
        return ResponseEntity.ok(paymentsService.listAll());
    }

    @PutMapping("/status")
    public ResponseEntity<PaymentsRes> updateStatus(
            @Validated(ValidationGroup.Update.class) @RequestBody PaymentsReq req) throws Exception {
        log.debug("REST request to update payment status: {}", req);
        return ResponseEntity.ok(paymentsService.updateStatus(req));
    }
}