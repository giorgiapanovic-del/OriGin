package com.betacom.origin.services.interfaces;
import com.betacom.origin.DTO.input.LoginReq;
import com.betacom.origin.DTO.input.RegisterReq;
import com.betacom.origin.DTO.output.AuthRes;

public interface IAuthService {
    AuthRes login(LoginReq req);
    AuthRes register(RegisterReq req);
}