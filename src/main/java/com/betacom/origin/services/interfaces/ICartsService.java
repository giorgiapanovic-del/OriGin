package com.betacom.origin.services.interfaces;

import com.betacom.origin.DTO.input.CartItemsReq;
import com.betacom.origin.DTO.output.CartsRes;

public interface ICartsService {

    CartsRes getByUserId(Integer userId) throws Exception;
    void addItem(CartItemsReq req) throws Exception;
    void updateItemQuantity(CartItemsReq req) throws Exception;
    void removeItem(Integer cartItemId) throws Exception;
    void clearCart(Integer userId) throws Exception;

}