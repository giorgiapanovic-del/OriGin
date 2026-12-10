package com.betacom.origin.services.implementations;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.betacom.origin.DTO.input.PaymentsReq;
import com.betacom.origin.DTO.output.PaymentsRes;
import com.betacom.origin.mapper.PaymentsMap;
import com.betacom.origin.models.Orders;
import com.betacom.origin.models.Payments;
import com.betacom.origin.repositories.IOrdersRepository;
import com.betacom.origin.repositories.IPaymentsRepository;
import com.betacom.origin.services.interfaces.IPaymentsService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentsImpl implements IPaymentsService {

    private final IPaymentsRepository paymentsR;
    private final IOrdersRepository ordersR;

    @Transactional
    @Override
    public PaymentsRes createPayment(PaymentsReq req) throws Exception {
        log.debug("createPayment {}", req);

        Orders order = ordersR.findById(req.getOrderId())
                .orElseThrow(() -> new Exception("Order not found"));

        if (paymentsR.findByOrderId(order.getId()).isPresent()) {
            throw new Exception("Payment already exists for this order");
        }

        if ("CANCELLED".equalsIgnoreCase(order.getStatus())) {
            throw new Exception("Cannot pay a cancelled order");
        }

        Payments payment = new Payments();
        payment.setOrder(order);
        payment.setProvider(req.getProvider());
        payment.setAmount(order.getTotalAmount());

        String txId = (req.getTransactionId() != null && !req.getTransactionId().isBlank())
                ? req.getTransactionId()
                : "TXN-" + UUID.randomUUID().toString().substring(0, 12).toUpperCase();
        payment.setTransactionId(txId);

        String status = (req.getStatus() != null && !req.getStatus().isBlank())
                ? req.getStatus().toUpperCase()
                : "COMPLETED";
        payment.setStatus(status);

        if ("COMPLETED".equals(status) || "PAID".equals(status)) {
            payment.setPaidAt(LocalDateTime.now());
            order.setStatus("PAID");
            ordersR.save(order);
        }

        Payments saved = paymentsR.save(payment);
        return PaymentsMap.buildPaymentsRes(saved);
    }

    @Override
    public PaymentsRes getById(Integer id) throws Exception {
        log.debug("getById {}", id);
        Payments payment = paymentsR.findById(id)
                .orElseThrow(() -> new Exception("Payment not found"));
        return PaymentsMap.buildPaymentsRes(payment);
    }

    @Override
    public PaymentsRes getByOrderId(Integer orderId) throws Exception {
        log.debug("getByOrderId {}", orderId);
        Payments payment = paymentsR.findByOrderId(orderId)
                .orElseThrow(() -> new Exception("Payment not found for order " + orderId));
        return PaymentsMap.buildPaymentsRes(payment);
    }

    @Override
    public PaymentsRes getByTransactionId(String transactionId) throws Exception {
        log.debug("getByTransactionId {}", transactionId);
        Payments payment = paymentsR.findByTransactionId(transactionId)
                .orElseThrow(() -> new Exception("Payment not found for transaction " + transactionId));
        return PaymentsMap.buildPaymentsRes(payment);
    }

    @Override
    public List<PaymentsRes> listAll() {
        log.debug("listAll");
        return paymentsR.findAll().stream()
                .map(PaymentsMap::buildPaymentsRes)
                .toList();
    }

    @Transactional
    @Override
    public PaymentsRes updateStatus(PaymentsReq req) throws Exception {
        log.debug("updateStatus {}", req);

        if (req.getStatus() == null || req.getStatus().isBlank()) {
            throw new Exception("Status is required");
        }

        Payments payment = paymentsR.findById(req.getId())
                .orElseThrow(() -> new Exception("Payment not found"));

        String newStatus = req.getStatus().toUpperCase();
        payment.setStatus(newStatus);

        if (req.getTransactionId() != null && !req.getTransactionId().isBlank()) {
            payment.setTransactionId(req.getTransactionId());
        }

        Orders order = payment.getOrder();
        if ("COMPLETED".equals(newStatus) || "PAID".equals(newStatus)) {
            if (payment.getPaidAt() == null) {
                payment.setPaidAt(LocalDateTime.now());
            }
            if (order != null) {
                order.setStatus("PAID");
                ordersR.save(order);
            }
        } else if ("REFUNDED".equals(newStatus) || "FAILED".equals(newStatus)) {
            if (order != null) {
                order.setStatus("CANCELLED");
                ordersR.save(order);
            }
        }

        Payments saved = paymentsR.save(payment);
        return PaymentsMap.buildPaymentsRes(saved);
    }
}