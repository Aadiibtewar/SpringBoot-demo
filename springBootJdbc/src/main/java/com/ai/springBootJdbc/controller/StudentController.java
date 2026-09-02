package com.ai.springBootJdbc.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ai.springBootJdbc.entity.Student;
import com.ai.springBootJdbc.service.StudentService;

@RestController
@RequestMapping("api")
public class StudentController {

	private StudentService studentService;
	
	public StudentController( StudentService studentService) {
		this.studentService = studentService;
	}
	
	@PostMapping()
	public ResponseEntity<Student> createStudent(@RequestBody Student student) {
		Student studentResp= studentService.createStudent(student);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(studentResp);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable int id){
		Student studentResp = studentService.getStudentById(id);
		return ResponseEntity.ok(studentResp);
	}
	
	@GetMapping()
	public ResponseEntity<List<Student>> getAllStudents(){
		List<Student> studentResp = studentService.getAllStudents();
		return ResponseEntity.ok(studentResp);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<Student> updateStudent(@PathVariable int id , @RequestBody Student student){
		Student studentResp = studentService.updateStudent(id,student);
		return ResponseEntity.ok(studentResp);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<Student> deleteStudent(@PathVariable int id){
		studentService.deleteStudent(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
}
