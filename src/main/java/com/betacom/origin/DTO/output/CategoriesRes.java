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

public class CategoriesRes {
	private Integer id;
    private String description;
    private boolean isActive;
    private Integer displayOrder;


}
