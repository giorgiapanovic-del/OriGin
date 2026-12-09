package com.betacom.origin.models;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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

	@Column(name = "item_name_snapshot")
	private String itemNameSnapshot;

	@Column(name = "item_type")
	private String itemType;

	@Column(name = "quantity")
	private Integer quantity;

	@Column(name = "subtotal")
	private Long subtotal;

	@Column(name = "unit_price")
	private Long unitPrice;

	@Column(name = "custom_gin_id")
	private Integer customGinId;

	@Column(name = "order_id")
	private Integer orderId;

	@Column(name = "product_id")
	private Integer productId;
}