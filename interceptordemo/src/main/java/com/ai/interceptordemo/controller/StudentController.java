package com.ai.interceptordemo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ai.interceptordemo.dto.Student;
import com.ai.interceptordemo.service.StudentService;

@RestController
@RequestMapping("api/student")
public class StudentController {

	private StudentService service;
	public StudentController(StudentService service) {
		this.service = service;
	}
	
	@PostMapping
	public ResponseEntity<Student> createStudent(@RequestBody Student student){
		System.out.println("Controller called");
		Student studentResp =  service.createStudent(student);
		return ResponseEntity.status(HttpStatus.CREATED).body(studentResp);
		
	}
	
}
