package com.betacom.origin.mapper;


import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import com.betacom.origin.DTO.output.CartsRes;
import com.betacom.origin.models.CartItems;
import com.betacom.origin.models.Carts;

public class CartsMap {

    public static CartsRes buildCartsRes(Carts cart, List<CartItems> items) {
        List<CartsRes.CartItemRes> itemResList = (items != null)
                ? items.stream().map(CartsMap::buildCartItemRes).toList()
                : Collections.emptyList();

        int totalItems = itemResList.stream()
                .mapToInt(CartsRes.CartItemRes::getQuantity)
                .sum();

        BigDecimal totalAmount = itemResList.stream()
                .map(CartsRes.CartItemRes::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return CartsRes.builder()
                .id(cart.getId())
                .userId(cart.getUtente() != null ? cart.getUtente().getUserName() : null)
                .createdAt(cart.getCreatedAt())
                .updatedAt(cart.getUpdatedAt())
                .totalItems(totalItems)
                .totalAmount(totalAmount)
                .items(itemResList)
                .build();
    }

    private static CartsRes.CartItemRes buildCartItemRes(CartItems item) {
        boolean isProduct = item.getProduct() != null;
        BigDecimal subtotal = item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity()));

        return CartsRes.CartItemRes.builder()
                .id(item.getId())
                .itemType(isProduct ? "PRODUCT" : "CUSTOM_GIN")
                .productId(isProduct ? item.getProduct().getId() : null)
                .customGinId(!isProduct && item.getCustomGin() != null ? item.getCustomGin().getId() : null)
                .name(isProduct
                        ? item.getProduct().getName()
                        : (item.getCustomGin() != null ? item.getCustomGin().getName() : "Custom Gin"))
                .imageUrl(isProduct ? item.getProduct().getImageUrl() : null)
                .quantity(item.getQuantity())
                .unitPrice(item.getUnitPrice())
                .subtotal(subtotal)
                .build();
    }
}
