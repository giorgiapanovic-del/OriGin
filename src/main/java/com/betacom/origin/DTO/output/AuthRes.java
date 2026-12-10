
package com.betacom.origin.DTO.output;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthRes {

    private String accessToken;
    private String tokenType;
    private String userName;
    private String role;

}
