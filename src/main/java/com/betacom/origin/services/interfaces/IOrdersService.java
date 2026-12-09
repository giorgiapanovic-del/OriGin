package com.betacom.origin.services.interfaces;

import java.util.List;

import com.betacom.origin.DTO.input.OrdersReq;
import com.betacom.origin.DTO.output.OrdersRes;

public interface IOrdersService {

    OrdersRes checkoutFromCart(OrdersReq req) throws Exception;

    OrdersRes getById(Integer id) throws Exception;

    OrdersRes getByOrderNumber(String orderNumber) throws Exception;

    List<OrdersRes> listByUser(String userId);

    List<OrdersRes> listAll();

    void updateStatus(OrdersReq req) throws Exception;

}
