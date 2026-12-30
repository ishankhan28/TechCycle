package com.techcycle.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
@AttributeOverride(name = "id",column = @Column(name="product_id"))
@Getter
@Setter
@NoArgsConstructor
public class Product extends BaseEntity {

   

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "seller_id", nullable = false)
    private User seller;

    @Column(nullable = false, length = 50)
    private String title;

    @Column(length = 50)
    private String brand;

    @Column(nullable = false)
    private String model;

    @Column(length = 30)
    private String processor;

    @Column(length = 30)
    private String ram;

    @Column(length = 30)
    private String storage;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductCondition productCondition;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String imageUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "product_category", nullable = false)
    private ProductCategory productCategory = ProductCategory.LAPTOP;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductStatus productStatus = ProductStatus.AVAILABLE;

}