package com.betacom.origin.DTO.input;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class AddressesReq {

    @NotNull(groups = ValidationGroup.Update.class, message = "Address ID is required")
    private Integer id;

    @NotNull(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "ID utente is required")
    private Integer utente;

    @NotBlank(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "Street is required")
    private String street;

    @NotBlank(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "City is required")
    private String city;

    @NotBlank(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "CAP is required")
    private String postalCode;

    @NotBlank(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "Province is required")
    private String province;

    @NotBlank(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "Country is required")
    private String country;

    private Boolean isDefault = false;
}