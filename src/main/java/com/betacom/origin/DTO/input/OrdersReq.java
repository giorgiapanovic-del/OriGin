package com.betacom.origin.DTO.input;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class OrdersReq {

    @NotNull(groups = ValidationGroup.Update.class, message = "Order ID is required")
    private Integer id;

    private String notes;

    @PositiveOrZero(message = "Shipping cost cannot be negative")
    private BigDecimal shippingCost;

    private String status;

    @NotNull(groups = ValidationGroup.Create.class, message = "Shipping address ID is required")
    private Integer shippingAddressId;

    @NotNull(groups = ValidationGroup.Create.class, message = "User ID is required")
    private Integer userId;
}