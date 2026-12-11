package com.betacom.origin.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.betacom.origin.models.OrderItems;

@Repository
public interface IOrderItemsRepository extends JpaRepository<OrderItems, Integer>{
	
	List<OrderItems> findAllByOrderId(Integer orderId);

	boolean existsByCustomGin_Id(Integer id);
}
