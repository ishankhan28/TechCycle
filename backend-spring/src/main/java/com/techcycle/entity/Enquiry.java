package com.techcycle.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "enquiry")
@AttributeOverride(name = "id",column = @Column(name="enquiry_id"))
@Getter
@Setter
@NoArgsConstructor
public class Enquiry extends BaseEntity {


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "buyer_id", nullable = false)
    private User buyer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private String message;

    @Column(length = 255)
    private String reply;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EnquiryStatus status = EnquiryStatus.PENDING;

    @Column(nullable = false, updatable = false)
    private LocalDate enquiryDate;

    private LocalDate replyDate;

    @PrePersist
    void onCreate() {
        enquiryDate = LocalDate.now();
    }
}