package com.betacom.origin.services.interfaces;
import java.util.List;

import com.betacom.origin.DTO.input.CustomGinReq;
import com.betacom.origin.DTO.output.CustomGinRes;

public interface ICustomGinService {
	void create(CustomGinReq req) throws Exception;
	void update(CustomGinReq req) throws Exception;
	void delete(Integer id) throws Exception;
	
	List<CustomGinRes> listByUser(Integer userId);
	List<CustomGinRes> listByUserAndStatus(Integer userId, String status);
	CustomGinRes getById(Integer id) throws Exception;

	


}
