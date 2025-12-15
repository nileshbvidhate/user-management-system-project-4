package com.usermgmt.entity;

import java.time.LocalDate;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.usermgmt.enums.Gender;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
@Table(name="users")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer userId;
	private String name;
	private String email;
	private String phoneNumber;
	private LocalDate dob;
	private String pwd;
	
	@Enumerated(EnumType.STRING)
	private Gender gender;
	
	@JoinColumn(name="country_id")
	@ManyToOne
	private Country country;
	
	@JoinColumn(name="state_id")
	@ManyToOne
	private State state;
	
	@JoinColumn(name="city_id")
	@ManyToOne
	private City city;
	
	private String pwdUpdated;
	
	@CreationTimestamp
	private LocalDate createdAt;
	
	@UpdateTimestamp
	private LocalDate updatedAt;
}

