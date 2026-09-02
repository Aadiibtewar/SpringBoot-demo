package com.ai.hibernate_demo.Entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Data
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long empId;
	
	@NotBlank(message = "Name is required")
	@Size(min = 2,max = 50,message = "Name must be between 2 and 50 characters")
	private String name;
	
	@NotBlank(message = "Email is required")
	@Email(message = "invalid email format")
	@Column(nullable = false, unique = true ,length = 50)
	private String email;
	
	@NotBlank(message = "Phone is required")
	@Column(nullable = false, unique = true, length = 10)
	@Pattern(regexp = "^[6-9][0-9]{9}$")
	private String phone;
	
	@NotNull(message = "Salary is required")
	@Positive(message = "Salary must be positive")
	@Column(nullable = false)
	private Double salary; 
	// we can use BigDecimal for salary which give precision and scale
	
	@Embedded
	private Address address;
	
//	
	
}
