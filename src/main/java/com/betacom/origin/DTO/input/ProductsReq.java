package com.betacom.origin.DTO.input;

import java.math.BigDecimal;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductsReq {
    @NotNull(groups = ValidationGroup.Update.class)
    @Positive(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    private Integer id;
    @NotBlank(groups = ValidationGroup.Create.class)
    @Size(max = 100, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    @Pattern(regexp = ".*\\S.*", groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    private String name;

    @Size(max = 500, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    private String description;

    @Size(max = 255, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    private String imageUrl;

    private Boolean isActive;

    private Boolean isFeatured;

    @NotNull(groups = ValidationGroup.Create.class)
    @PositiveOrZero(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    @Digits(integer = 8, fraction = 2, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    private BigDecimal price;

    @NotBlank(groups = ValidationGroup.Create.class)
    @Size(max = 50, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    @Pattern(regexp = ".*\\S.*", groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    private String productType;

    @PositiveOrZero(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    private Integer stockQuantity;

}
