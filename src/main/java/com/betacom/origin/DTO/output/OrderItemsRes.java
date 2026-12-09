package com.betacom.origin.DTO.output;

import java.time.LocalDateTime;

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
public class OrderItemsRes {
	private Integer id;
	private String itemNameSnapshot;
	private String itemType;
	private Integer quantity;
	private Long subtotal;
	private Long unitPrice;
	private Integer customGinId;
	private Integer orderId;
	private Integer productId;
}
