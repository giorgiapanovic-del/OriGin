package com.betacom.origin.models;

import java.math.BigDecimal;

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
@Table(name = "botanicals")
public class Botanicals {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@ManyToOne
	@JoinColumn(name = "category_id")
	private Categories category;
	
	private String name;
	
	private String description;
	
	@Column(name = "aromatic_notes")
	private String aromaticNotes;
	
	@Column(name = "extra_price", precision = 10, scale = 2)
	private BigDecimal extraPrice;
	
	@Column(name = "image_url")
	private String imageUrl;
	
	@Column(name = "is_available")
	private Boolean isAvailable;

}
