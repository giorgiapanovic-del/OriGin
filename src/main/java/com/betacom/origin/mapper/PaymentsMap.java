package com.betacom.origin.mapper;

import java.util.List;

import com.betacom.origin.DTO.output.CategoriesRes;
import com.betacom.origin.DTO.output.OrdersRes;
import com.betacom.origin.DTO.output.PaymentsRes;
import com.betacom.origin.models.Orders;
import com.betacom.origin.models.Payments;

public class PaymentsMap {

	public static PaymentsRes buildPaymentsRes(Payments p) {
        if (p == null) {
            return null;
        }
        return PaymentsRes.builder()
                .id(p.getId())
                .orderId(p.getOrder() != null ? p.getOrder().getId() : null)
                .provider(p.getProvider())
                .transactionId(p.getTransactionId())
                .amount(p.getAmount())
                .status(p.getStatus())
                .paidAt(p.getPaidAt())
                .createdAt(p.getCreatedAt())
                .build();
    }
}
