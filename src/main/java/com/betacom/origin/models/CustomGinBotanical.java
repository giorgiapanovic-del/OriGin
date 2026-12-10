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
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
    name = "custom_gin_botanicals",
    uniqueConstraints = {
        @UniqueConstraint(
            columnNames = {"id_custom_gin", "id_botanical"}
        )
    }
)
public class CustomGinBotanical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_custom_gin_botanical")
    private Integer id;

    @ManyToOne
    @JoinColumn(
        name = "id_custom_gin",
        nullable = false
    )
    private CustomGin customGin;

    @ManyToOne
    @JoinColumn(
        name = "id_botanical",
        nullable = false
    )
    private Botanicals botanical;

    @Column(
        name = "extra_price_snapshot",
        nullable = false,
        precision = 10,
        scale = 2
    )
    private BigDecimal extraPriceSnapshot;
    
    @Column(nullable = false)
    private Integer intensity;

}