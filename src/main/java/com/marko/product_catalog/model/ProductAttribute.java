package com.marko.product_catalog.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "product_attribute")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductAttribute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String attributeKey;

    private String attributeValue;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
}