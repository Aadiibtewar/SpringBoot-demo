package com.ai.hibernate_demo.Service;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Service;

import com.ai.hibernate_demo.Entity.Employee;
import com.ai.hibernate_demo.repository.EmployeeRepository;

import jakarta.persistence.EntityExistsException;
import jakarta.transaction.Transactional;

@Service
public class EmployeeService {

	private EmployeeRepository employeeRepository;
	
	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	@Transactional
	public void createEmployee(Employee employee) {

				employeeRepository.save(employee);
		
	}

	public Employee findById(Long id) {
		
		Employee employee =  employeeRepository.findById(id);
		if(employee !=null) {
			return employee; 
		}
		throw new RuntimeException("No Data Found!");
	}
	
	@Transactional
	public void deleteEmployee(Long id) {
		if(employeeRepository.findById(id)==null) {
			throw new RuntimeException("Employee not found!");
		}
		employeeRepository.deleteEmployee(id);
	}
	
	@Transactional
	public void updateEmployee(Long id, Employee employee) {

	    Employee existingEmployee =
	    		employeeRepository.findById(id);

	    if (existingEmployee != null) {

	        existingEmployee.setName(employee.getName());
	        existingEmployee.setEmail(employee.getEmail());
	        existingEmployee.setPhone(employee.getPhone());
	        existingEmployee.setSalary(employee.getSalary());

	    }
	}
}
