package com.ai.interceptordemo.service;

import org.springframework.stereotype.Service;

import com.ai.interceptordemo.dto.Student;
import com.ai.interceptordemo.exception.UserAlreadyExistException;
import com.ai.interceptordemo.repository.StudentRepository;

@Service

public class StudentService {

	private StudentRepository repository;
	
	public StudentService(StudentRepository repository) {
		this.repository= repository;
	}
	
	public Student createStudent(Student student) {
		System.out.println("Service called");
		if(!(getStudent(student.getId())==null)) {
			throw new UserAlreadyExistException("user with Id is already present");
		}
		
		return repository.createStudent(student);
	}
	
	public Student getStudent(Integer id) {
		return repository.getStudent(id);
	}
}
