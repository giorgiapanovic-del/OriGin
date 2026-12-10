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

import com.betacom.origin.DTO.input.OrdersReq;
import com.betacom.origin.DTO.input.ValidationGroup;
import com.betacom.origin.DTO.output.OrdersRes;
import com.betacom.origin.services.interfaces.IOrdersService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrdersController {

    private final IOrdersService ordersService;

    @PostMapping("/checkout")
    public ResponseEntity<OrdersRes> checkout(@Validated(ValidationGroup.Create.class) @RequestBody OrdersReq req)
            throws Exception {
        log.debug("REST request to checkout order: {}", req);
        OrdersRes created = ordersService.checkoutFromCart(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrdersRes> getById(@PathVariable Integer id) throws Exception {
        log.debug("REST request to get order by id: {}", id);
        return ResponseEntity.ok(ordersService.getById(id));
    }

    @GetMapping("/number/{orderNumber}")
    public ResponseEntity<OrdersRes> getByOrderNumber(@PathVariable String orderNumber) throws Exception {
        log.debug("REST request to get order by number: {}", orderNumber);
        return ResponseEntity.ok(ordersService.getByOrderNumber(orderNumber));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrdersRes>> listByUser(@PathVariable Integer userId) {
        log.debug("REST request to list orders for user id: {}", userId);
        return ResponseEntity.ok(ordersService.listByUser(userId));
    }

    @GetMapping
    public ResponseEntity<List<OrdersRes>> listAll() {
        log.debug("REST request to list all orders");
        return ResponseEntity.ok(ordersService.listAll());
    }

    @PutMapping("/status")
    public ResponseEntity<Void> updateStatus(@Validated(ValidationGroup.Update.class) @RequestBody OrdersReq req)
            throws Exception {
        log.debug("REST request to update order status: {}", req);
        ordersService.updateStatus(req);
        return ResponseEntity.ok().build();
    }
}