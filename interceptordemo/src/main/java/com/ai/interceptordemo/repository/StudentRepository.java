package com.ai.interceptordemo.repository;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.ai.interceptordemo.dto.Student;
@Repository
public class StudentRepository {

	private Map<Integer, Student> studentDb= new HashMap<Integer, Student>();
	
	public Student createStudent(Student student) {
		studentDb.put(student.getId(), student);
		return student;
	}
	
	public Student getStudent(Integer id) {
		return studentDb.getOrDefault(id, null);
	}
}
