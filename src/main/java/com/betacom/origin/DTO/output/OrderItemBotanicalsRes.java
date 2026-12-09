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
public class OrderItemBotanicalsRes{
	private Integer id;
	private String botanicalNameSnapshot;
	private Long extraPriceSnapshot;
	private Integer botanicalId;
	private Integer orderItemId;
}
