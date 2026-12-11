package com.betacom.origin.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.betacom.origin.models.CartItems;

@Repository
public interface ICartItemsRepository extends JpaRepository<CartItems, Integer> {

    List<CartItems> findAllByCart_Id(Integer cartId);

    Optional<CartItems> findByCart_IdAndProduct_Id(Integer cartId, Integer productId);

    Optional<CartItems> findByCart_IdAndCustomGin_Id(Integer cartId, Integer customGinId);

    void deleteAllByCart_Id(Integer cartId);

	boolean existsByCustomGin_Id(Integer id);

}
