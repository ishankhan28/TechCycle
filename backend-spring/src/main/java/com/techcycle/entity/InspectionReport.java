package com.techcycle.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "inspection_report")
@AttributeOverride(name = "id",column = @Column(name="report_id"))
@Getter
@Setter
@NoArgsConstructor
public class InspectionReport extends BaseEntity {

   

    // unique = one inspection has at most one report
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "inspection_id", nullable = false, unique = true)
    private Inspection inspection;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OverallCondition overallCondition;

    @Column(columnDefinition = "TEXT")
    private String hardwareDetails;

    @Column(columnDefinition = "TEXT")
    private String performanceDetails;

    @Column(columnDefinition = "TEXT")
    private String issuesFound;

    @Column(name = "recommendations", columnDefinition = "TEXT")
    private String recommendation;

    @Column(columnDefinition = "TEXT")
    private String remarks;

    @Column(nullable = false, updatable = false)
    private LocalDateTime submittedAt;

    @PrePersist
    void onCreate() {
        submittedAt = LocalDateTime.now();
    }
}
