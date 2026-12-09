package com.betacom.origin.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.betacom.origin.models.Orders;

@Repository
public interface IOrdersRepository extends JpaRepository<Orders, Integer>{

	List<Orders> findAllByUtenteUserNameOrderByCreatedAtDesc(String userId);
	
	List<Orders> findAllByStatusOrderByCreatedAtDesc(String status);
	
	Optional<Orders> findByOrderNumber(String orderNumber);
}
