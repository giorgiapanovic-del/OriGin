package com.betacom.origin.DTO.input;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoriesReq {

	@NotNull(groups = ValidationGroup.Update.class, message = "Category id is required")
	private Integer id;

	@NotNull(groups = ValidationGroup.Create.class, message = "Category name is required")
	@NotBlank(groups = ValidationGroup.Create.class, message = "Category name is required")
	@Size(max = 100, message = "Category name invalid")
	private String name;

	@Size(max = 500, message = "Category description invalid")
	private String description;

	@NotNull(groups = ValidationGroup.Create.class, message = "Category order is required")
	@PositiveOrZero(message = "Category order invalid")
	private Integer displayOrder;

	private Boolean isActive;

}