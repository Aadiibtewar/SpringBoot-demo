package com.ai.aopDemo.service;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Service;

import com.ai.aopDemo.dto.Student;
import com.ai.aopDemo.repository.StudentRepository;

@Service
public class StudentService {

	private StudentRepository repository;
	
	public StudentService(StudentRepository repository) {
		this.repository=repository;
	}
	
	public Student  createStudent(Student student) {

		repository.createStudent(student);

//		throw new RuntimeException();
		
		return student;
	}
	
	public Student getStudent(Integer id) {
		return repository.getStudent(id);
	}

}
