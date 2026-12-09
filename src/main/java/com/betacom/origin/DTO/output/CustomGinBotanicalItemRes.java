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
public class CustomGinBotanicalItemRes {
    private Integer botanicalId;
    private String botanicalName;
    private String categoryName;
    private String imageUrl;
    private BigDecimal extraPriceSnapshot;
    private Integer intensity;
}
