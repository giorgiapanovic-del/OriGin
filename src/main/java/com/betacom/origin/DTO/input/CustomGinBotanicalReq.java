package com.betacom.origin.DTO.input;

 
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomGinBotanicalReq {

    @NotNull(
        groups = ValidationGroup.Update.class,
        message = "cgb-no-id"
    )
    private Integer id;

    @NotNull(
        groups = ValidationGroup.Create.class,
        message = "cgb-gin-ntfnd"
    )
    @Positive(message = "cgb-gin-invalid")
    private Integer idCustomGin;

    @NotNull(
        groups = ValidationGroup.Create.class,
        message = "cgb-botanical-ntfnd"
    )
    @Positive(message = "cgb-botanical-invalid")
    private Integer idBotanical;

}