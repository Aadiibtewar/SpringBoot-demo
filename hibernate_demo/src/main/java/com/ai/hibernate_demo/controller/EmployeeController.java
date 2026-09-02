package com.ai.hibernate_demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ai.hibernate_demo.Entity.Employee;
import com.ai.hibernate_demo.Service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/employee")
public class EmployeeController {

	private EmployeeService employeeService;
	
	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
		// TODO Auto-generated constructor stub
	}
	
	@PostMapping
	public ResponseEntity<String> createEmployee(@Valid @RequestBody Employee employee) {
		employeeService.createEmployee(employee);
		return ResponseEntity.status(HttpStatus.CREATED).body("Done!");
	}
	
	@GetMapping("{id}")
	public ResponseEntity<Employee> findById(@PathVariable Long id){
		Employee employee = employeeService.findById(id);
		return ResponseEntity.status(HttpStatus.OK).body(employee);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<String> DeleteEmployee(@PathVariable Long id) {
		employeeService.deleteEmployee(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
	
	@PutMapping("{id}")
	public ResponseEntity<String> updateEmployee(@PathVariable Long id, @Valid @RequestBody Employee employee){
		employeeService.updateEmployee(id, employee);
		return ResponseEntity.status(HttpStatus.OK).body("Update Success");
	}
	
}
