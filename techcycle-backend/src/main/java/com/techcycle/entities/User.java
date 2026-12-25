package com.techcycle.entities;

import java.time.LocalDate;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


//lombok 
@NoArgsConstructor
@Getter
@Setter
@ToString(exclude = "password")
@Entity 
@Table(name = "users") // to declare table name


public class User{
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Long userId;
	@Column(name="name",length = 50,nullable = false)//varchar(20)
	private String name;	
	@Column(length = 50,unique = true,nullable = false)//adds UNIQUE constraint
	private String email;
	@Column(nullable = false)//NOT NULL constraint
	private String password;
	private String phone;
	@Column(name="user_role",nullable=false)
	@Enumerated(EnumType.STRING)
	private UserRole userRole;
	private String city;
	private String area;
	public User(String name, String email, String password, String phone,
			UserRole userRole,String city,String area) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.phone = phone;
		this.userRole = userRole;
		this.city=city;
		this.area=area;
	}
	
}
