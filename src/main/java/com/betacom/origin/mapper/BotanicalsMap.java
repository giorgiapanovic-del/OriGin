package com.betacom.origin.mapper;

import java.util.List;

import com.betacom.origin.DTO.output.BotanicalsRes;
import com.betacom.origin.models.Botanicals;

public class BotanicalsMap {

    public static List<BotanicalsRes> buildBotanicalsRes(List<Botanicals> lB) {
        return lB.stream()
                .map(b -> buildBotanicalsRes(b))
                .toList();
    }

    public static BotanicalsRes buildBotanicalsRes(Botanicals b) {
        return BotanicalsRes.builder()
                .id(b.getId())
                .categoryId(b.getCategory() != null ? b.getCategory().getId() : null)
                .categoryName(b.getCategory() != null ? b.getCategory().getName() : null)
                .name(b.getName())
                .description(b.getDescription())
                .aromaticNotes(b.getAromaticNotes())
                .extraPrice(b.getExtraPrice())
                .imageUrl(b.getImageUrl())
                .isAvailable(b.getIsAvailable())
                .build();
    }
}
