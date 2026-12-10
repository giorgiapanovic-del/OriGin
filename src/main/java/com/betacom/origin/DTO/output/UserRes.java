package com.betacom.origin.DTO.output;

import java.time.LocalDate;
import com.betacom.origin.enums.Roles;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRes {
    private Integer id;
    private String userName;
    private LocalDate birthDate;
    private LocalDate createdAt;
    private String email;
    private String firstName;
    private String lastName;
    private Boolean isActive;
    private Roles role;
}
