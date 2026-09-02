package com.ai.hibernate_internal_demo.service;

import com.ai.hibernate_internal_demo.HibernateInternalDemoApplication;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ai.hibernate_internal_demo.entity.Employee;
import com.ai.hibernate_internal_demo.exception.EmployeeNotFoundException;
import com.ai.hibernate_internal_demo.repository.EmployeeRepository;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@Service
public class EmployeeService {

	private EmployeeRepository employeeRepository;
	
	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}
	
	@Transactional
	public Long createEmployee( Employee employee) {
		employeeRepository.save(employee);
		
		return employee.getId();
		
	}

	public Employee getEmployeeById(Long id) {
		Employee employee = employeeRepository.findEmployeeById(id);
		if(employee == null) {
			throw new EmployeeNotFoundException("Employee not Found!");
		}
		return employee;
	}

	public void deleteEmployee(Long id) {
		Employee employee = employeeRepository.findEmployeeById(id);
		if(employee == null) {
			throw new EmployeeNotFoundException("Employee Not Found with id "+ id);
		}
		
		employeeRepository.deleteEmployee(employee);
		
	}

	public void updateEmployee(Long id, Employee employee) {
		Employee employeeResp = getEmployeeById(id);
		
		if(employeeResp == null) {
			throw new EmployeeNotFoundException("Employee not found with id "+id);
		}
		
		employeeResp.setName(employee.getName());
		employeeResp.setPhone(employee.getPhone());
		employeeResp.setEmail(employee.getEmail());
		employeeResp.setSalary(employee.getSalary());
	}

	public List<Employee> getAllEmployees() {
		List<Employee> employees = employeeRepository.getAllEmployees();
		return employees;
	}

	
}
