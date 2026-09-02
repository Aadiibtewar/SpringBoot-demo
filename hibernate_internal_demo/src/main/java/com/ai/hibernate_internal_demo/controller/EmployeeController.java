package com.ai.hibernate_internal_demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.ai.hibernate_internal_demo.entity.Employee;
import com.ai.hibernate_internal_demo.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/employee")
public class EmployeeController {

	private EmployeeService employeeService;
	
	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	@PostMapping()
	public ResponseEntity<String> createEmployee(@Valid @RequestBody Employee employee){
		Long id = employeeService.createEmployee(employee);
		return ResponseEntity.status(HttpStatus.CREATED).body("Employee Create with id "+ id);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<Employee> getEmployeeById(Long id){
		Employee employee = employeeService.getEmployeeById(id);
		return ResponseEntity.status(HttpStatus.OK).body(employee);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteEmployee(Long id){
		employeeService.deleteEmployee(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Employee Deleted!");
	}
	
	@PutMapping("{id}")
	public ResponseEntity<String> updateEmployee(Long id, @Valid @RequestBody Employee employee){
		employeeService.updateEmployee(id, employee);
		return ResponseEntity.status(HttpStatus.OK).body("Employee updated!");
	}
	
	@GetMapping()
	public ResponseEntity<List<Employee>>getAllEmployees(){
		List<Employee> employees = employeeService.getAllEmployees();
		return ResponseEntity.status(HttpStatus.OK).body(employees);
	}
}
