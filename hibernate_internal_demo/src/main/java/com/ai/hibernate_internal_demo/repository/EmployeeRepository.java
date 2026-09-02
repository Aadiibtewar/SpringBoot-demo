package com.ai.hibernate_internal_demo.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.ai.hibernate_internal_demo.entity.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class EmployeeRepository {

	@PersistenceContext
	private EntityManager entityManager;
	
	public void save(Employee employee) {
		entityManager.persist(employee);
		entityManager.persist(employee);
		
	}
	
	public Employee findEmployeeById(Long id) {
		
		Employee employee = entityManager.find(Employee.class, id);
		return employee;
	}
	public void deleteEmployee(Employee employee) {
		entityManager.remove(employee);
	}

	public List<Employee> getAllEmployees() {
		String sql= "SELECT * FROM employee_new";
		
		List<Employee> employees = entityManager.createNativeQuery(sql,Employee.class).getResultList();
		return employees;
	}
	
	
}
