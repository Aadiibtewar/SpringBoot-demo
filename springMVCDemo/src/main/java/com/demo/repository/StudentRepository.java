package com.demo.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

import com.demo.entity.Student;
@Component
public class StudentRepository {

	private Map<Long, Student> studentDB;
	
	public StudentRepository() {

		studentDB = new HashMap<>();
	
	}
	
	public Student save(Student student) {
		
		studentDB.put(student.getId(), student);
		
		return student;
		
	}
	
	public Student findById(Long id) {
		return studentDB.getOrDefault(id,null);
	}
	
	public List<Student> findAll(){
		
		return new ArrayList<Student>(studentDB.values());
	}
	
	
	
	
	
}
