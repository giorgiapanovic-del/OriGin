package com.betacom.origin.DTO.output;

import java.math.BigDecimal;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductsRes {
    private Integer id;
    private String name;
    private String description;
    private String imageUrl;
    private Boolean isActive;
    private Boolean isFeatured;
    private BigDecimal price;
    private String productType;
    private Integer stockQuantity;
}
