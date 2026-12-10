package com.betacom.origin.DTO.input;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductBotanicalsReq {
    @NotNull(groups = ValidationGroup.Update.class)
    @Positive(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    private Integer id;
    @NotNull(groups = ValidationGroup.Create.class)
    @Positive(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    private Integer productId;

    @NotNull(groups = ValidationGroup.Create.class)
    @Positive(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    private Integer botanicalId;

}
