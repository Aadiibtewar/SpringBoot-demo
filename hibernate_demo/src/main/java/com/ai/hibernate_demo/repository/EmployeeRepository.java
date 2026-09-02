package com.ai.hibernate_demo.repository;

import org.springframework.stereotype.Repository;

import com.ai.hibernate_demo.Entity.Employee;
import com.ai.hibernate_demo.dto.EmployeeRespDto;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class EmployeeRepository {
	
	@PersistenceContext
	private EntityManager entityManager;


	public void save(Employee employee) {
		entityManager.persist(employee);
		System.out.println("employee created!");
	}
	
	public Employee findById(Long id) {
		Employee employee = entityManager.find(Employee.class, id);
		return employee;
	}
	
	public void deleteEmployee(Long id) {
		Employee employee = findById(id);
		entityManager.remove(employee);
	}
	
	
}
