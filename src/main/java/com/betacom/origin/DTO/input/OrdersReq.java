package com.betacom.origin.DTO.input;

import java.math.BigDecimal;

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
public class OrdersReq {
	
	private Integer id;

	private String notes;

	@PositiveOrZero(message = "shipping cost cannot be negative")
	private BigDecimal shippingCost;

	private String status;

	@NotNull(message = "shipping address ID is required")
	private Integer shippingAddressId;

	@NotBlank (message = " User ID is required")
	private String userId;
}