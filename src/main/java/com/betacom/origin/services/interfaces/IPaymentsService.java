package com.betacom.origin.services.interfaces;

import java.util.List;

import com.betacom.origin.DTO.input.PaymentsReq;
import com.betacom.origin.DTO.output.PaymentsRes;

public interface IPaymentsService {

    PaymentsRes createPayment(PaymentsReq req) throws Exception;

    PaymentsRes getById(Integer id) throws Exception;

    PaymentsRes getByOrderId(Integer orderId) throws Exception;

    PaymentsRes getByTransactionId(String transactionId) throws Exception;

    List<PaymentsRes> listAll();

    PaymentsRes updateStatus(PaymentsReq req) throws Exception;

}