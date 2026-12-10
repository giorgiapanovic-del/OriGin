package com.betacom.origin.DTO.output;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddressesRes {
	
	private Integer id;
	private Integer userId;
	private String street;
	private String city;
	private String postalCode;
	private String province;
	private String country;
	private Boolean isDefault;

}
