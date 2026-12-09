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
public class OrdersReq {
	@NotNull(groups = ValidationGroup.Update.class, message = "id-required")
	private Integer id;

	@NotBlank(groups = ValidationGroup.Create.class, message = "notes-required")
	private String notes;

	@NotBlank(groups = ValidationGroup.Create.class, message = "orderNumber-required")
	private String orderNumber;

	@NotNull(groups = ValidationGroup.Create.class, message = "shippingCost-required")
	@PositiveOrZero(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "shippingCost-invalid")
	private Integer shippingCost;

	@NotBlank(groups = ValidationGroup.Create.class, message = "status-required")
	private String status;

	@NotNull(groups = ValidationGroup.Create.class, message = "totalAmount-required")
	@PositiveOrZero(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "totalAmount-invalid")
	private Integer totalAmount;

	@NotNull(groups = ValidationGroup.Create.class, message = "shippingAddressId-required")
	private Integer shippingAddressId;

	@NotNull(groups = ValidationGroup.Create.class, message = "userId-required")
	private Integer userId;
}