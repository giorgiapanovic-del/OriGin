package com.betacom.origin.services.interfaces;

import java.util.List;
import com.betacom.origin.DTO.input.ProductsReq;
import com.betacom.origin.DTO.output.ProductsRes;

public interface IProductsService {
    void create(ProductsReq req) throws Exception;
    void update(ProductsReq req) throws Exception;
    void delete(Integer id) throws Exception;

    List<ProductsRes> list();
    ProductsRes getById(Integer id) throws Exception;
    List<ProductsRes> listActive();
    List<ProductsRes> listFeatured();
    List<ProductsRes> listByProductType(String productType);
}
