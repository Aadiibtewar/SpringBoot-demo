package com.ai.filterdemo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ai.filterdemo.dto.StudentDTO;
import com.ai.filterdemo.service.StudentService;

@RestController
@RequestMapping("/api/student")
public class StudentController {

	private StudentService service;

	public StudentController(StudentService service) {
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<StudentDTO> createStudent(@RequestBody StudentDTO dto) {

		StudentDTO dto2= service.createStudent(dto);

		return ResponseEntity.status(HttpStatus.CREATED).body(dto2);
	}
}
