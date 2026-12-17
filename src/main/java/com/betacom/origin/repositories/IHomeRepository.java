package com.betacom.origin.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.betacom.origin.models.Home;

@Repository
public interface IHomeRepository extends JpaRepository<Home, Integer> {
	
}