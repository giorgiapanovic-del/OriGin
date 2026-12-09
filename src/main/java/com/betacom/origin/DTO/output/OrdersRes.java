package com.betacom.origin.DTO.output;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class OrdersRes {
	private Integer id;
	private LocalDateTime createdAt;
	private String notes;
	private String orderNumber;
	private BigDecimal shippingCost;
	private String status;
	private BigDecimal totalAmount;
	private LocalDateTime updatedAt;
	private Integer shippingAddressId;
	private Integer userId;
	private List<OrderItemsRes> items;
	private PaymentsRes payment;
}
