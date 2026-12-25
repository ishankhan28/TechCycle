package com.healthcare.dtos;

import com.techcycle.entities.BloodGroup;
import com.techcycle.entities.Gender;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class PatientResp {
	private Gender gender;
	private BloodGroup bloodGroup;
	private String familyHistory;

}
