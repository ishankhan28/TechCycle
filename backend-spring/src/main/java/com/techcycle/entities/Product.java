
package com.techcycle.entities;

import java.math.BigDecimal;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "products")
@AttributeOverride(name= "id", column = @Column(name="product_id"))
public class Product extends BaseEntity{

    @ManyToOne
    @JoinColumn(name = "seller_id", nullable = false)
    private User user;
    
    @Column(length = 50,nullable=false)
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

    @Column(nullable = false,precision = 10,scale = 2)
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(name = "product_condition", nullable = false)
    private ProductCondition productCondition;

    @Column(columnDefinition = "TEXT")
    private String description;
    
    private ProductCategory productCategory;
    
    @Column(columnDefinition = "TEXT")
    private String imageUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "product_status", nullable = false)
    private ProductStatus productStatus;
}
