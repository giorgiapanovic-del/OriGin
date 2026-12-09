package com.betacom.origin.DTO.input;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomGinReq {

    @NotNull(
        groups = ValidationGroup.Update.class,
        message = "cgin-no-id"
    )
    private Integer id;

    @NotBlank(
        groups = ValidationGroup.Create.class,
        message = "cgin-name-ntfnd"
    )
    @Size(
        max = 100,
        message = "cgin-name-invalid"
    )
    private String name;

    @NotEmpty(
        groups = ValidationGroup.Create.class,
        message = "cgin-botanicals-ntfnd"
    )
    @Size(
        max = 5,
        message = "cgin-max-botanicals"
    )
    private List<@NotNull Integer> idBotanicals;

}