package com.techcycle.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "inspection")
@AttributeOverride(name = "id",column = @Column(name="inspection_id"))
@Getter
@Setter
@NoArgsConstructor
public class Inspection extends BaseEntity {

   

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "buyer_id", nullable = false)
    private User buyer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // null until a tester is assigned
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tester_id")
    private User tester;

    @Enumerated(EnumType.STRING)
    @Column(name = "inspection_status", nullable = false)
    private InspectionStatus inspectionStatus = InspectionStatus.REQUESTED;

    @Column(nullable = false, updatable = false)
    private LocalDateTime requestedAt;

    private LocalDateTime assignedAt;

    // optional: only if you charge an inspection fee
    @Column(precision = 10, scale = 2)
    private BigDecimal inspectionFee;

    @PrePersist
    void onCreate() {
        requestedAt = LocalDateTime.now();
    }
}
