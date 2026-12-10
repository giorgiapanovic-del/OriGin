package com.betacom.origin.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.betacom.origin.models.OrderItemBotanicals;

@Repository
public interface IOrderItemBotanicalsRepository extends JpaRepository<OrderItemBotanicals, Integer> {

    List<OrderItemBotanicals> findAllByOrderItemId(Integer orderItemId);
}