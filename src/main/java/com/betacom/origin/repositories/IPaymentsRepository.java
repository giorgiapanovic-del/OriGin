package com.betacom.origin.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.betacom.origin.models.Payments;

@Repository
public interface IPaymentsRepository extends JpaRepository<Payments, Integer> {

    Optional<Payments> findByOrderId(Integer orderId);

    Optional<Payments> findByTransactionId(String transactionId);
}