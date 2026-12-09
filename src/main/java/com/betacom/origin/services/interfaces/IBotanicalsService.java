package com.betacom.origin.services.interfaces;

import java.util.List;

import com.betacom.origin.DTO.input.BotanicalsReq;
import com.betacom.origin.DTO.output.BotanicalsRes;

public interface IBotanicalsService {

    void create(BotanicalsReq req) throws Exception;
    void update(BotanicalsReq req) throws Exception;
    void delete(Integer id) throws Exception;

    List<BotanicalsRes> list();
    List<BotanicalsRes> listAvailable();
    List<BotanicalsRes> listByCategory(Integer categoryId);
    BotanicalsRes getById(Integer id) throws Exception;

}
