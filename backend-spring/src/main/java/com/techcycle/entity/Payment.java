package com.techcycle.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@AttributeOverride(name = "id",column = @Column(name="payment_id"))
@Getter
@Setter
@NoArgsConstructor
public class Payment extends BaseEntity {

  
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "buyer_id", nullable = false)
    private User buyer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "inspection_id", nullable = false)
    private Inspection inspection;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus paymentStatus = PaymentStatus.CREATED;

    @Column(name = "payment_orderid", nullable = false, unique = true)
    private String razorpayOrderId;

    @Column(name = "razorpay_paymentid", unique = true)
    private String razorpayPaymentId;

    private LocalDateTime paymentDate;

}