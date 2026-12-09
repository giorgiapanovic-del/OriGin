package com.betacom.origin.DTO.input;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class PaymentsReq {
	@NotNull(groups = ValidationGroup.Update.class, message = "id-required")
	private Integer id;

	@NotNull(groups = ValidationGroup.Create.class, message = "amount-required")
	@PositiveOrZero(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "amount-invalid")
	private Long amount;

	@NotBlank(groups = ValidationGroup.Create.class, message = "provider-required")
	private String provider;

	@NotBlank(groups = ValidationGroup.Create.class, message = "status-required")
	private String status;

	@NotBlank(groups = ValidationGroup.Create.class, message = "transactionId-required")
	private String transactionId;

	@NotNull(groups = ValidationGroup.Create.class, message = "orderId-required")
	private Integer orderId;
}