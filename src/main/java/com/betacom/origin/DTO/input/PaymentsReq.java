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
	
	private Integer id;

	@NotBlank( message = "payment provider is required")
	private String provider;

	private String status;

	private String transactionId;

	@NotNull(message = "Order ID is required")
	private Integer orderId;
}