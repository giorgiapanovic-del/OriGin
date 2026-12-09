package com.betacom.origin.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.betacom.origin.models.Addresses;

public interface IAddressesRepository extends JpaRepository<Addresses, Integer>{
	List<Addresses> findAllByUtenteUserId(String userId);

}
