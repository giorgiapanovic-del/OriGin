package com.betacom.origin.mapper;

import java.util.List;

import com.betacom.origin.DTO.output.CategoriesRes;
import com.betacom.origin.models.Categories;

public class CategoriesMap {

    public static List<CategoriesRes> buildCategoriesRes(List<Categories> lC) {
        return lC.stream()
                .map(c -> buildCategoriesRes(c))
                .toList();
    }

    public static CategoriesRes buildCategoriesRes(Categories c) {
        return CategoriesRes.builder()
                .id(c.getId())
                .name(c.getName())
                .description(c.getDescription())
                .displayOrder(c.getDisplayOrder())
                .isActive(c.getIsActive())
                .build();
    }
}
