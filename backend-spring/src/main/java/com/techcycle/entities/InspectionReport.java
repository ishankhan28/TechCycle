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
@Table(name="inspection_report")
@AttributeOverride(name="id",column = @Column(name="report_id"))
@Getter
@Setter
public class InspectionReport extends BaseEntity {
	
	@ManyToOne
	@JoinColumn(name="inspection_id",unique = true,nullable = false)
	private Inspection inspectionId;
	
	@Column(name="overall_condition")
	private String overallCondition;
	
	@Column(name = "hardware_details")
	private String hardwareDetails;
	
	private String recommendations;
	
	private String remarks;
	
	private LocalDate submittedAt;
}
