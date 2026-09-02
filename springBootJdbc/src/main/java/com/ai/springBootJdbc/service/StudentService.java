package com.ai.springBootJdbc.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ai.springBootJdbc.Exception.StudentNotFoundException;
import com.ai.springBootJdbc.entity.Student;
import com.ai.springBootJdbc.repository.StudentRepository;

@Service
public class StudentService {

	private StudentRepository repository;
	
	public StudentService(StudentRepository repository) {
		this.repository=repository;
	}
	public Student createStudent(Student student) {
		return repository.createStudent(student);

	}
	public Student getStudentById(int id) {
		Student studentResp =repository.getStudentById(id);
		if(studentResp != null) {
			return studentResp;
		}
		throw new StudentNotFoundException("Student with id "+id +" not found!");
	}
	public Student updateStudent(int id, Student student) {
		
		return repository.updateStudent(id, student);
	}
	public void deleteStudent(int id) {
		
		repository.deleteStudent(id);
	}
	public List<Student> getAllStudents() {
		
		return repository.getAllStudents();
	}

	

	
}
