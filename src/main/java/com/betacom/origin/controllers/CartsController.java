package com.betacom.origin.controllers;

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

import com.betacom.origin.DTO.input.CartItemsReq;
import com.betacom.origin.DTO.input.ValidationGroup;
import com.betacom.origin.DTO.output.CartsRes;
import com.betacom.origin.services.interfaces.ICartsService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/carts")
@RequiredArgsConstructor
public class CartsController {

    private final ICartsService cartService;

    @GetMapping("/{userId}")
    public ResponseEntity<CartsRes> getByUserId(@PathVariable Integer userId) throws Exception {
        log.debug("REST request to get cart for user id: {}", userId);
        return ResponseEntity.ok(cartService.getByUserId(userId));
    }

    @PostMapping("/items")
    public ResponseEntity<Void> addItem(@Validated(ValidationGroup.Create.class) @RequestBody CartItemsReq req)
            throws Exception {
        log.debug("REST request to add item to cart: {}", req);
        cartService.addItem(req);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/items")
    public ResponseEntity<Void> updateItemQuantity(
            @Validated(ValidationGroup.Update.class) @RequestBody CartItemsReq req) throws Exception {
        log.debug("REST request to update cart item quantity: {}", req);
        cartService.updateItemQuantity(req);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/items/{cartItemId}")
    public ResponseEntity<Void> removeItem(@PathVariable Integer cartItemId) throws Exception {
        log.debug("REST request to remove cart item id: {}", cartItemId);
        cartService.removeItem(cartItemId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/clear/{userId}")
    public ResponseEntity<Void> clearCart(@PathVariable Integer userId) throws Exception {
        log.debug("REST request to clear cart for user id: {}", userId);
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
}