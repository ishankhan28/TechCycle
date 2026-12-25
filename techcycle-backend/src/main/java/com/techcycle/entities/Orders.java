package com.techcycle.entities;

import java.time.LocalDate;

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

@Entity
@Table
public class Orders {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer orderId;
@ManyToOne
@JoinColumn(name = "buyer_id")
private User buyer;
@ManyToOne
@JoinColumn(name = "product_id")
private Product product;
@Column(name = "total_amount", nullable = false)
private Double totalAmount;
@Enumerated(EnumType.STRING)
private OrderStatus orderStatus;
@Column(name = "order_date", nullable = false)
private LocalDate orderDate;
@Column(name = "delivery_address", nullable = false)
private String deliveryAddress;
public Integer getOrderId() {
	return orderId;
}
public void setOrderId(Integer orderId) {
	this.orderId = orderId;
}
public User getBuyer() {
	return buyer;
}
public void setBuyer(User buyer) {
	this.buyer = buyer;
}
public Product getProduct() {
	return product;
}
public void setProduct(Product product) {
	this.product = product;
}
public Double getTotalAmount() {
	return totalAmount;
}
public void setTotalAmount(Double totalAmount) {
	this.totalAmount = totalAmount;
}
public OrderStatus getOrderStatus() {
	return orderStatus;
}
public void setOrderStatus(OrderStatus orderStatus) {
	this.orderStatus = orderStatus;
}
public LocalDate getOrderDate() {
	return orderDate;
}
public void setOrderDate(LocalDate orderDate) {
	this.orderDate = orderDate;
}
public String getDeliveryAddress() {
	return deliveryAddress;
}
public void setDeliveryAddress(String deliveryAddress) {
	this.deliveryAddress = deliveryAddress;
}
}
