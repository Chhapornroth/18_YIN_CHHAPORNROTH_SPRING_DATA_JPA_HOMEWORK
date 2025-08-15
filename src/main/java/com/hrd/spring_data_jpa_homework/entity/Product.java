package com.hrd.spring_data_jpa_homework.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long productId;

    private String name;

    @Column(name = "unit_price")
    private BigDecimal unitPrice;

    @Column(columnDefinition = "TEXT")
    private String description;
}