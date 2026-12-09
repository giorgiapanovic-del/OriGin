package com.betacom.origin.models;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "categories")
public class Categories {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_category")
	private Integer id;
	
	@Column(name = "name", nullable = false, unique = true, length = 100)
	private String name;
	
	@Column(name = "description", length = 500)
	private String description;
	
	@Column(name = "display_order", nullable = false)
	private Integer displayOrder;
	
	@Column(name = "is_active", nullable = false)
	private Boolean isActive;
	
	@OneToMany(mappedBy = "category", fetch = FetchType.LAZY)
	private List<Botanicals> botanicals = new ArrayList<>();
}