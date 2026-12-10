package com.betacom.origin.mapper;

import java.util.List;
import com.betacom.origin.DTO.output.ProductsRes;
import com.betacom.origin.models.Products;

public class ProductsMap {
    public static List<ProductsRes> buildProductsRes(List<Products> items) {
        return items.stream().map(ProductsMap::buildProductsRes).toList();
    }

    public static ProductsRes buildProductsRes(Products item) {
        return ProductsRes.builder()
                .id(item.getId())
                .name(item.getName())
                .description(item.getDescription())
                .imageUrl(item.getImageUrl())
                .isActive(item.getIsActive())
                .isFeatured(item.getIsFeatured())
                .price(item.getPrice())
                .productType(item.getProductType())
                .stockQuantity(item.getStockQuantity())
                .build();
    }
}
