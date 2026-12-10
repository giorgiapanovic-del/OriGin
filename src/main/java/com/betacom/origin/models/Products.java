package com.betacom.origin.models;

import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Entity
@Table(name = "products")
public class Products {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false, length = 100)
    private String name;
    @Column(length = 500)
    private String description;
    @Column(name = "image_url")
    private String imageUrl;
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;
    @Column(name = "is_featured", nullable = false)
    private Boolean isFeatured = false;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;
    @Column(name = "product_type", nullable = false, length = 50)
    private String productType;
    @Column(name = "stock_quantity", nullable = false)
    private Integer stockQuantity = 0;
}
