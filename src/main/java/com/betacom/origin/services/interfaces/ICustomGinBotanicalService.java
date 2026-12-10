package com.betacom.origin.services.interfaces;

import java.util.List;

import com.betacom.origin.DTO.input.BotanicalItemReq;
import com.betacom.origin.models.CustomGin;

public interface ICustomGinBotanicalService {

    void updateBotanicals(
        CustomGin customGin,
        List<BotanicalItemReq> botanicals
    ) throws Exception;
}