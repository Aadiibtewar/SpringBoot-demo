package com.ai.aopDemo.repository;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.ai.aopDemo.dto.Student;

@Repository
public class StudentRepository {

	private Map<Integer, Student> db = new HashMap<Integer, Student>();
	
	public Student createStudent(Student student) {
		if(!db.containsKey(student.getId())) {
			
			db.put(student.getId(), student);
		}
		return student;
	}
	
	public Student getStudent(Integer id) {
		if (!db.containsKey(id)) {
			return null;
		}
		return db.getOrDefault(id, null);
	}
	
}
