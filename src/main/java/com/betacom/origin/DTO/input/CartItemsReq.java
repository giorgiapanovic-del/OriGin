package com.betacom.origin.DTO.input;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class CartItemsReq {

    @NotNull(groups = ValidationGroup.Update.class, message = "Cart item id is required")
    private Integer id;

    @NotNull(groups = ValidationGroup.Create.class, message = "User id is required")
    private String userId;

    private Integer productId;

    private Integer customGinId;

    @NotNull(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "Quantity is required")
    @Min(value = 1, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "Quantity must be at least 1")
    private Integer quantity;

}
