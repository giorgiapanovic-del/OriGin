package com.betacom.origin.DTO.output;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class CustomGinRes {
	private Integer id;
    private Integer userId;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private String name;
    private String status;
    private BigDecimal totalExtraPrice;


}
