package com.betacom.origin.models;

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
@Table(name = "order_item_botanicals")
public class OrderItemBotanicals {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(name = "botanical_name_snapshot")
	private String botanicalNameSnapshot;

	@Column(name = "extra_price_snapshot")
	private Long extraPriceSnapshot;

	@ManyToOne
	@JoinColumn(name = "botanical_id")
	private Botanicals botanical;

	@ManyToOne
	@JoinColumn(name = "order_item_id")
	private OrderItems orderItem;
	
	@Column(nullable = false)
	private Integer intensity;
}

