package com.betacom.origin.services.interfaces;

import java.util.List;
import com.betacom.origin.DTO.input.ProductBotanicalsReq;
import com.betacom.origin.DTO.output.ProductBotanicalsRes;

public interface IProductBotanicalsService {
    void create(ProductBotanicalsReq req) throws Exception;
    void update(ProductBotanicalsReq req) throws Exception;
    void delete(Integer id) throws Exception;

    List<ProductBotanicalsRes> list();
    ProductBotanicalsRes getById(Integer id) throws Exception;
    List<ProductBotanicalsRes> listByProduct(Integer productId);
    List<ProductBotanicalsRes> listByBotanical(Integer botanicalId);
}
