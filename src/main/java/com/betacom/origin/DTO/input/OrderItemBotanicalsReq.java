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
public class OrderItemBotanicalsReq {
	@NotNull(groups = ValidationGroup.Update.class, message = "id-required")
	private Integer id;

	@NotBlank(groups = ValidationGroup.Create.class, message = "botanicalNameSnapshot-required")
	private String botanicalNameSnapshot;

	@NotNull(groups = ValidationGroup.Create.class, message = "extraPriceSnapshot-required")
	@PositiveOrZero(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "extraPriceSnapshot-invalid")
	private Integer extraPriceSnapshot;

	@NotNull(groups = ValidationGroup.Create.class, message = "botanicalId-required")
	private Integer botanicalId;

	@NotNull(groups = ValidationGroup.Create.class, message = "orderItemId-required")
	private Integer orderItemId;
}