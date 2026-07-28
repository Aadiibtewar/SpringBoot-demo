package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.entity.Student;
import com.demo.repository.StudentRepository;

@Service
public class StudentService {

	private StudentRepository studentRepository;
	
	@Autowired
	public StudentService(StudentRepository studentRepository) {

		this.studentRepository = studentRepository;
	
	}
	
	public Student createStudent(Student student) {
		return studentRepository.save(student);
	}
	
	public Student getStudent(Long id) {
		
		return studentRepository.findById(id);
	}
	
	public List<Student> getAllStudent() {
		return studentRepository.findAll();
	}
	
	
}
