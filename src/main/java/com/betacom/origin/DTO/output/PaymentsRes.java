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
public class PaymentsRes{
	private Integer id;
	private BigDecimal amount;
	private LocalDateTime createdAt;
	private LocalDateTime paidAt;
	private String provider;
	private String status;
	private String transactionId;
	private Integer orderId;
}