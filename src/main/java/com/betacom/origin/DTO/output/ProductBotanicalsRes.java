package com.betacom.origin.DTO.output;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductBotanicalsRes {
    private Integer id;
    private Integer productId;
    private Integer botanicalId;
    private String productName;
    private String botanicalName;
}
