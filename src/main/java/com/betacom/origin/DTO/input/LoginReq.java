package com.betacom.origin.DTO.input;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginReq {

    @NotBlank
    @Size(max = 100)
    private String userName;

    @NotBlank
    @Size(min = 8, max = 72)
    private String password;

}
