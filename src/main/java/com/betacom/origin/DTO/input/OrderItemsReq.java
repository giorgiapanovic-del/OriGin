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
public class OrderItemsReq {
	@NotNull(groups = ValidationGroup.Update.class, message = "id-required")
	private Integer id;

	@NotBlank(groups = ValidationGroup.Create.class, message = "itemNameSnapshot-required")
	private String itemNameSnapshot;

	@NotBlank(groups = ValidationGroup.Create.class, message = "itemType-required")
	private String itemType;

	@NotNull(groups = ValidationGroup.Create.class, message = "quantity-required")
	@Positive(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "quantity-invalid")
	private Integer quantity;

	@NotNull(groups = ValidationGroup.Create.class, message = "subtotal-required")
	@PositiveOrZero(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "subtotal-invalid")
	private Integer subtotal;

	@NotNull(groups = ValidationGroup.Create.class, message = "unitPrice-required")
	@PositiveOrZero(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "unitPrice-invalid")
	private Integer unitPrice;

	@NotNull(groups = ValidationGroup.Create.class, message = "customGinId-required")
	private Integer customGinId;

	@NotNull(groups = ValidationGroup.Create.class, message = "orderId-required")
	private Integer orderId;

	@NotNull(groups = ValidationGroup.Create.class, message = "productId-required")
	private Integer productId;
}