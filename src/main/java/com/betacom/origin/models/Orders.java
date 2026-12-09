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
@Table(name = "orders")
public class Orders {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@Column(name = "notes")
	private String notes;

	@Column(name = "order_number")
	private String orderNumber;

	@Column(name = "shipping_cost")
	private Long shippingCost;

	@Column(name = "status")
	private String status;

	@Column(name = "total_amount")
	private Long totalAmount;

	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	@Column(name = "shipping_address_id")
	private Integer shippingAddressId;

	@Column(name = "user_id")
	private Integer userId;
}

