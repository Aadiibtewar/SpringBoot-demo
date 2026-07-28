package com.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.entity.Student;
import com.demo.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {

	private StudentService service ;
	
	public StudentController(StudentService service) {

		this.service = service;
	}
	
	@PostMapping()
	public ResponseEntity<Student> createStudent(@RequestBody Student studentReq ) {
		Student studentResp = service.createStudent(studentReq);
		if(studentResp==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
		return ResponseEntity.status(HttpStatus.CREATED).body(studentResp);
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Student> getStudent(
		@PathVariable("id") Long id){
		Student student = service.getStudent(id);
		
		if(student==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(student);
	}
	@GetMapping()
	public ResponseEntity<List<Student>> getAllStudent(){
		List<Student> student = service.getAllStudent();
		if(student.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(student);
	}
	
}

