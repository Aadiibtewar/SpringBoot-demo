package com.ai.hibernate_internal_demo.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Table(name = "employee_new")
@Data
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Name is required!")
	@Size(min = 2 , max = 50 , message = "name should between 2 and 50 character")
	@Pattern(regexp = "^[a-zA-Z]+( [a-zA-Z]+)*$", message = "Name must contain alphabet and space")
	private String name;
	
	@NotBlank(message = "Phone is required!")
	@Column(nullable = false, unique = true, length = 10)
	@Pattern(regexp = "^[6-9][0-9]{9}", message = "Phone must 10 digit and start with 6-9")
	private String phone;
	
	@NotBlank(message = "email is required")
	@Column(nullable = false, unique = true)
	@Email
	private String email;
	
	@NotNull(message = "salary is required")
	@DecimalMax(value = "10000000")
	@Column(precision = 10, scale = 2)
	@Positive(message = "Salary must positive")
	private BigDecimal salary;
	
	@CreationTimestamp
	private LocalDateTime creationTime;
}
