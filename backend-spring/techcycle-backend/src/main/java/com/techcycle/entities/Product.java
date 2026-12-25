package com.techcycle.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name="products")
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="product_id",nullable = false,unique = true)
	private Long productId;
	
	@ManyToOne
	@JoinColumn(name="seller_id",nullable = false)
	private User user;
	
	private String brand;
	
	@Column(nullable=false)
	private String model;
	
	private String processor;
	
	private String ram;
	
	private String storage;
	
	
	@Column(nullable = false)
	private double price;
	
	@Enumerated(EnumType.STRING)
	@Column(name="product_condition",nullable=false)
	private ProductCondition productCondition;
	
	private String description;
	
	private String imageUrl;
	
	@Enumerated(EnumType.STRING)
	@Column(name="product_status",nullable=false)
	private ProductStatus productStatus;
	
	
}
