package com.betacom.origin.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.apache.catalina.User;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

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
@Table(name = "orders")
public class Orders {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@CreationTimestamp
	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@Column(name = "notes")
	private String notes;

	@Column(name = "order_number")
	private String orderNumber;

	@Column(name = "shipping_cost")
	private BigDecimal shippingCost;

	@Column(name = "status")
	private String status;

	@Column(name = "total_amount")
	private BigDecimal totalAmount;

	@UpdateTimestamp
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	@ManyToOne
	@JoinColumn(name = "shipping_address_id")
	private Addresses shippingAddress;

	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;
}

