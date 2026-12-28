package com.techcycle.entities;

import java.time.LocalDateTime;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="inspection")
@AttributeOverride(name="id",column = @Column(name="inspection_id"))
@Getter
@Setter
public class Inspection extends BaseEntity {
	
	@ManyToOne
	@JoinColumn(name="buyer_id",nullable=false)
	private User buyer;
	
	@ManyToOne
	@JoinColumn(name="product_id",nullable=false)
	private Product product;
	
	@Enumerated(EnumType.STRING)
	@Column(name="inspection_status")
	private InspectionStatus inspectionStatus;
	
	@Column(name="requested_at")
	LocalDateTime requestedAt;
	
	@Column(name="assigned_at")
	LocalDateTime assignedAt;
	
}
