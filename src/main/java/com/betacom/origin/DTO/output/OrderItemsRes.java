package com.betacom.origin.DTO.output;

import java.math.BigDecimal;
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
	private BigDecimal subtotal;
	private BigDecimal unitPrice;
	private Integer customGinId;
	private Integer productId;
	
}
