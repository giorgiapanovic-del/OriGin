package com.betacom.origin.DTO.input;


import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class BotanicalsReq {

    @NotNull(groups = ValidationGroup.Update.class, message = "Id is required")
    private Integer id;

    @NotNull(groups = ValidationGroup.Create.class, message = "Category id is required")
    private Integer categoryId;

    @NotNull(groups = ValidationGroup.Create.class, message = "Name is required")
    @NotBlank(groups = ValidationGroup.Create.class, message = "Name is required")
    private String name;

    private String description;

    private String aromaticNotes;

    private BigDecimal extraPrice;

    private String imageUrl;

    private Boolean isAvailable;

}