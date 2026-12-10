package com.betacom.origin.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.betacom.origin.models.Products;

@Repository
public interface IProductsRepository extends JpaRepository<Products, Integer> {
    List<Products> findAllByIsActiveTrue();
    List<Products> findAllByIsActiveTrueAndIsFeaturedTrue();
    List<Products> findAllByProductTypeAndIsActiveTrue(String productType);
}
