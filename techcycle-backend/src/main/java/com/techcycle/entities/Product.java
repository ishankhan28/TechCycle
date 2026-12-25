package com.techcycle.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
<<<<<<< HEAD
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

=======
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
>>>>>>> 938f0312637ec1e56f425294a3e3537402787e18
@Entity
@Table(name="products")
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
<<<<<<< HEAD
	@Column(name="product_id")
	private Long productId;
	
	private String brand;
	
=======
	@Column(name="product_id",nullable = false,unique = true)
	private Long productId;
	
	@ManyToOne
	@JoinColumn(name="seller_id",nullable = false)
	private User user;
	
	private String brand;
	
	@Column(nullable=false)
>>>>>>> 938f0312637ec1e56f425294a3e3537402787e18
	private String model;
	
	private String processor;
	
	private String ram;
	
<<<<<<< HEAD
	private String Storage;
=======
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
	
>>>>>>> 938f0312637ec1e56f425294a3e3537402787e18
	
}
