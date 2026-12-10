package com.betacom.origin.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.betacom.origin.models.ProductBotanicals;

@Repository
public interface IProductBotanicalsRepository
        extends JpaRepository<ProductBotanicals, Integer> {

    List<ProductBotanicals> findAllByProduct_Id(Integer productId);

    List<ProductBotanicals> findAllByBotanical_Id(Integer botanicalId);

    boolean existsByProduct_IdAndBotanical_Id(
        Integer productId, Integer botanicalId
    );

    boolean existsByProduct_IdAndBotanical_IdAndIdNot(
        Integer productId, Integer botanicalId, Integer id
    );
}