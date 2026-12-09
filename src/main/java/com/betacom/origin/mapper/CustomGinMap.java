package com.betacom.origin.mapper;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import com.betacom.origin.DTO.output.CustomGinBotanicalItemRes;
import com.betacom.origin.DTO.output.CustomGinRes;
import com.betacom.origin.models.Botanicals;
import com.betacom.origin.models.CustomGin;
import com.betacom.origin.models.CustomGinBotanical;

public class CustomGinMap {

    public static CustomGinRes buildCustomGinsRes(CustomGin cg, List<CustomGinBotanical> associations) {
        if (cg == null) {
            return null;
        }

        List<CustomGinBotanicalItemRes> botanicalItems = (associations != null)
                ? associations.stream()
                        .filter(Objects::nonNull)
                        .map(CustomGinMap::mapBotanicalItem)
                        .toList()
                : Collections.emptyList();

        BigDecimal totalExtra = botanicalItems.stream()
                .map(CustomGinBotanicalItemRes::getExtraPriceSnapshot)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return CustomGinRes.builder()
                .id(cg.getId())
                .userId(cg.getUser() != null ? cg.getUser().getUserName() : null)
                .name(cg.getName())
                .status(cg.getStatus())
                .createdAt(cg.getCreatedAt())
                .updatedAt(cg.getUpdatedAt())
                .totalExtraPrice(totalExtra)
                .botanicals(botanicalItems)
                .build();
    }

    private static CustomGinBotanicalItemRes mapBotanicalItem(CustomGinBotanical cgb) {
        Botanicals botanical = cgb.getBotanical();

        return CustomGinBotanicalItemRes.builder()
                .botanicalId(botanical != null ? botanical.getId() : null)
                .botanicalName(botanical != null ? botanical.getName() : null)
                .categoryName(botanical != null && botanical.getCategory() != null
                        ? botanical.getCategory().getName()
                        : null)
                .imageUrl(botanical != null ? botanical.getImageUrl() : null)
                .extraPriceSnapshot(cgb.getExtraPriceSnapshot())
                .intensity(cgb.getIntensity())
                .build();
    }
}