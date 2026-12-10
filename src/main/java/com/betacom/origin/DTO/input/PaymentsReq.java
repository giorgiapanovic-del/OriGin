package com.betacom.origin.DTO.input;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class PaymentsReq {

    @NotNull(groups = ValidationGroup.Update.class, message = "Payment ID is required")
    private Integer id;

    @NotBlank(groups = ValidationGroup.Create.class, message = "Payment provider is required")
    private String provider;

    private String status;

    private String transactionId;

    @NotNull(groups = ValidationGroup.Create.class, message = "Order ID is required")
    private Integer orderId;
}