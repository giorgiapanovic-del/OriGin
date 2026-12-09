package com.betacom.origin.DTO.output;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BotanicalsRes {

    private Integer id;
    private Integer categoryId;
    private String categoryName;
    private String name;
    private String description;
    private String aromaticNotes;
    private BigDecimal extraPrice;
    private String imageUrl;
    private Boolean isAvailable;

}