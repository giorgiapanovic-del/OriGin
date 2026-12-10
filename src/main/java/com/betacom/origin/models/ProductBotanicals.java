package com.betacom.origin.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Entity
@Table(name = "product_botanicals", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"product_id", "botanical_id"})
})
public class ProductBotanicals {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Products product;
    
    @ManyToOne
    @JoinColumn(name = "botanical_id", nullable = false)
    private Botanicals botanical;
}
