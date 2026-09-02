package com.ai.hibernate_demo.dto;


import lombok.Data;

@Data
public class EmployeeRespDto {

	private Long id;
	private String name;
	private String email;
	private String phone;
	private Double salary;
}
