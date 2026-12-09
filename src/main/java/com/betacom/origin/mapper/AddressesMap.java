package com.betacom.origin.mapper;

import java.util.List;

import com.betacom.origin.DTO.output.AddressesRes;
import com.betacom.origin.models.Addresses;

public class AddressesMap {
	
	public static List<AddressesRes> buildAddressesRes (List<Addresses> lA) {
		return lA.stream()
				.map(a -> buildAddressesRes(a))
				.toList();
	}
	
	public static AddressesRes buildAddressesRes(Addresses a) {
		return AddressesRes.builder()
				.id(a.getId())
				.userId(a.getUser().getUserName())
				.street(a.getStreet())
				.city(a.getCity())
				.postalCode(a.getPostalCode())
				.province(a.getProvince())
				.country(a.getCountry())
				.isDefault(a.getIsDefault())
				.build();
	}

}
