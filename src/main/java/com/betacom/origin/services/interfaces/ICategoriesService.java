package com.betacom.origin.services.interfaces;
import java.util.List;

import com.betacom.origin.DTO.input.CategoriesReq;
import com.betacom.origin.DTO.output.CategoriesRes;

public interface ICategoriesService {
	void create(CategoriesReq req) throws Exception;
	void update(CategoriesReq req) throws Exception;
	void delete(Integer id) throws Exception;
	
	List<CategoriesReq> list();
	List<CategoriesReq> listActive();
	CategoriesRes getById(Integer id) throws Exception;

}
