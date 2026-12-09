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

    @NotNull(
        groups = ValidationGroup.Update.class,
        message = "cat-no-id"
    )
    private Integer id;

    @NotBlank(
        groups = ValidationGroup.Create.class,
        message = "cat-name-ntfnd"
    )
    @Size(
        max = 100,
        message = "cat-name-invalid"
    )
    private String name;

    @Size(
        max = 500,
        message = "cat-description-invalid"
    )
    private String description;

    @NotNull(
        groups = ValidationGroup.Create.class,
        message = "cat-order-ntfnd"
    )
    @PositiveOrZero(message = "cat-order-invalid")
    private Integer displayOrder;

    @NotNull(
        groups = ValidationGroup.Create.class,
        message = "cat-active-ntfnd"
    )
    private Boolean isActive;

}