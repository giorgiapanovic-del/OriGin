package com.betacom.origin.DTO.input;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomGinReq {

    @NotBlank(groups = ValidationGroup.Create.class,
            message = "cgin-name-ntfnd")
    @Size(max = 100, message = "cgin-name-invalid")
    private String name;

    @Valid
    @NotEmpty(groups = ValidationGroup.Create.class,
            message = "cgin-botanicals-ntfnd")
    @Size(min = 1, max = 5,
            message = "cgin-max-botanicals")
    private List<@NotNull BotanicalItemReq> botanicals;
}