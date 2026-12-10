package com.betacom.origin.mapper;

import java.util.List;
import com.betacom.origin.DTO.output.ProductBotanicalsRes;
import com.betacom.origin.models.ProductBotanicals;

public class ProductBotanicalsMap {
	
    public static List<ProductBotanicalsRes> buildProductBotanicalsRes(List<ProductBotanicals> items) {
        return items.stream().map(ProductBotanicalsMap::buildProductBotanicalsRes).toList();
    }

    public static ProductBotanicalsRes buildProductBotanicalsRes(ProductBotanicals item) {
        return ProductBotanicalsRes.builder()
                .id(item.getId())
                .productId(item.getProduct().getId())
                .botanicalId(item.getBotanical().getId())
                .productName(item.getProduct().getName())
                .botanicalName(item.getBotanical().getName())
                .build();
    }
}
