package com.betacom.origin.DTO.input;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class BotanicalItemReq {

    @NotNull(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "Botanical id is required")
    private Integer botanicalId;

    @NotNull(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "Intensity is required")
    @Min(value = 1, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "Intensity must be between 1 and 5")
    @Max(value = 5, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "Intensity must be between 1 and 5")
    private Integer intensity;
}