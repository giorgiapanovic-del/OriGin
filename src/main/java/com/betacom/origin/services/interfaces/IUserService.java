package com.betacom.origin.services.interfaces;

import java.util.List;
import com.betacom.origin.DTO.input.UserReq;
import com.betacom.origin.DTO.output.UserRes;

public interface IUserService {
    void create(UserReq req) throws Exception;
    void update(UserReq req) throws Exception;
    void delete(Integer id) throws Exception;

    List<UserRes> list();
    UserRes getById(Integer id) throws Exception;
    List<UserRes> listActive();
    UserRes getByUserName(String userName) throws Exception;
}
