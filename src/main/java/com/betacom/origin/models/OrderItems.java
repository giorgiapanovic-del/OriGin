package com.betacom.origin.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "order_items")
public class OrderItems {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(name = "item_name_snapshot", nullable = false)
	private String itemNameSnapshot;

	@Column(name = "item_type", nullable = false)
	private String itemType;

	@Column(name = "quantity", nullable = false)
	private Integer quantity;

	@Column(name = "subtotal")
	private BigDecimal subtotal;

	@Column(name = "unit_price")
	private BigDecimal unitPrice;

	@ManyToOne
	@JoinColumn(name = "custom_gin_id")
	private CustomGins customGin;

	@ManyToOne
	@JoinColumn(name = "order_id", nullable = false)
	private Orders order;

	@ManyToOne
	@JoinColumn(name = "product_id")
	private Products product;
	
}