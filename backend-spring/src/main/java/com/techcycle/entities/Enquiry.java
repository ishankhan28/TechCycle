package com.techcycle.entities;

import java.time.LocalDate;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="enquiry")
@AttributeOverride(name="id",column = @Column(name="enquiry_id",nullable = false))
@Getter
@Setter
@NoArgsConstructor
public class Enquiry extends BaseEntity{
	
	@ManyToOne
	@JoinColumn(name="buyer_id",nullable = false)
	private User buyer;
	@ManyToOne
	@JoinColumn(name="product_id",nullable = false)
	private Product product;
	
	@Column(nullable = false)
	private String message;
	
	private String reply;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Status status;
	
	@Column(nullable = false)
	private LocalDate enquiryDate;
	private LocalDate replyDate;
	

}
