package com.betacom.origin.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.betacom.origin.models.Carts;

@Repository
public interface ICartsRepository extends JpaRepository<Carts, Integer> {

    Optional<Carts> findByUtente_UserName(String userId);

}
