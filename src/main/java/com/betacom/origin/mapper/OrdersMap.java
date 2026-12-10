package com.betacom.origin.mapper;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

import com.betacom.origin.DTO.output.OrderItemBotanicalsRes;
import com.betacom.origin.DTO.output.OrderItemsRes;
import com.betacom.origin.DTO.output.OrdersRes;
import com.betacom.origin.models.OrderItemBotanicals;
import com.betacom.origin.models.OrderItems;
import com.betacom.origin.models.Orders;
import com.betacom.origin.models.Payments;

public class OrdersMap {

	public static OrderItemBotanicalsRes buildOrderItemBotanicalsRes(OrderItemBotanicals oib) {
		if (oib == null) {
			return null;
		}
		return OrderItemBotanicalsRes.builder()
				.id(oib.getId())
				.botanicalId(oib.getBotanical() != null ? oib.getBotanical().getId() : null)
				.botanicalNameSnapshot(oib.getBotanicalNameSnapshot())
				.extraPriceSnapshot(oib.getExtraPriceSnapshot())
				.intensity(oib.getIntensity())
				.build();
	}

	public static OrderItemsRes buildOrderItemsRes(OrderItems oi, List<OrderItemBotanicals> botanicals) {
		if (oi == null) {
			return null;
		}
		List<OrderItemBotanicalsRes> botanicalResList = botanicals != null
				? botanicals.stream()
						.filter(Objects::nonNull)
						.map(OrdersMap::buildOrderItemBotanicalsRes)
						.toList()
				: Collections.emptyList();

		return OrderItemsRes.builder()
				.id(oi.getId())
				.productId(oi.getProduct() != null ? oi.getProduct().getId() : null)
				.customGinId(oi.getCustomGin() != null ? oi.getCustomGin().getId() : null)
				.itemType(oi.getItemType())
				.itemNameSnapshot(oi.getItemNameSnapshot())
				.quantity(oi.getQuantity())
				.unitPrice(oi.getUnitPrice())
				.subtotal(oi.getSubtotal())
				.botanicals(botanicalResList)
				.build();
	}

	public static OrdersRes buildOrdersRes(Orders order, List<OrderItemsRes> items, Payments payment) {
		if (order == null) {
			return null;
		}
		return OrdersRes.builder()
				.id(order.getId())
				.userId(order.getUser() != null ? order.getUser().getId() : null)
				.shippingAddressId(order.getShippingAddress() != null ? order.getShippingAddress().getId() : null)
				.orderNumber(order.getOrderNumber())
				.status(order.getStatus())
				.totalAmount(order.getTotalAmount())
				.shippingCost(order.getShippingCost())
				.notes(order.getNotes())
				.createdAt(order.getCreatedAt())
				.updatedAt(order.getUpdatedAt())
				.items(items != null ? items : Collections.emptyList())
				.payment(payment != null ? PaymentsMap.buildPaymentsRes(payment) : null)
				.build();
	}
}