package com.betacom.origin.services.interfaces;

import java.util.List;

import com.betacom.origin.DTO.input.AddressesReq;
import com.betacom.origin.DTO.output.AddressesRes;

public interface IAddressesService {
	void create (AddressesReq req) throws Exception;
	void update (AddressesReq req) throws Exception;
	void delete (Integer id) throws Exception;
	
	List<AddressesRes> list();
	AddressesRes getById (Integer id) throws Exception;
	List<AddressesRes> listByUserId(Integer userId) throws Exception;

}
