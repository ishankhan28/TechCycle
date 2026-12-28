package com.techcycle.entities;

import java.time.LocalDate;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="payments")
@AttributeOverride(name="id",column = @Column(name="payment_id"))
@Getter
@Setter
public class Payment extends BaseEntity {

	@ManyToOne
	@JoinColumn(name="buyer_id",nullable = false)
	private User buyer;
	
	@ManyToOne
	@JoinColumn(name="inspection_id",nullable = false)
	private Inspection insepection;
	
	private double amount;
	
	@Column(name="payment_orderid",nullable = false,unique = true)
	String paymentOrderId;
	
	@Column(name="razorpay_paymentid",nullable = false)
	String razorpayPaymentId;
	
	
	LocalDate paymentDate;
	
}
