package com.betacom.origin.DTO.input;

import java.time.LocalDate;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserReq {
	
    @NotNull(groups = ValidationGroup.Update.class)
    @Positive(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    private Integer id;
    
    @NotBlank(groups = ValidationGroup.Create.class)
    @Size(max = 100, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    @Pattern(regexp = ".*\\S.*", groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    private String userName;

    @NotBlank(groups = ValidationGroup.Create.class)
    @Size(max = 100, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    @Pattern(regexp = ".*\\S.*", groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    private String firstName;

    @NotBlank(groups = ValidationGroup.Create.class)
    @Size(max = 100, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    @Pattern(regexp = ".*\\S.*", groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    private String lastName;

    @NotBlank(groups = ValidationGroup.Create.class)
    @Size(max = 100, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    @Pattern(regexp = ".*\\S.*", groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    @Email(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    private String email;

    @NotNull(groups = ValidationGroup.Create.class)
    @Past(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    private LocalDate birthDate;

    @NotBlank(groups = ValidationGroup.Create.class)
    @Size(min = 8, max = 72, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
    private String password;

}
