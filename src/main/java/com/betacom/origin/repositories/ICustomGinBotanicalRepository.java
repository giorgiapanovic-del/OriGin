package com.betacom.origin.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.betacom.origin.models.CustomGinBotanical;

@Repository

public interface ICustomGinBotanicalRepository extends JpaRepository<CustomGinBotanical, Integer>{
	 List<CustomGinBotanical> findAllByCustomGinId(Integer customGinId);

	

}
