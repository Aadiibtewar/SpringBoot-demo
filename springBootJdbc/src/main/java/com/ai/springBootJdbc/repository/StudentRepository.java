package com.ai.springBootJdbc.repository;

import com.ai.springBootJdbc.SpringBootJdbcApplication;
import com.ai.springBootJdbc.controller.StudentController;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.ai.springBootJdbc.entity.Student;

@Repository
public class StudentRepository {

	private JdbcTemplate jdbcTemplate;
	
	public StudentRepository(JdbcTemplate jdbcTemplate) {
	
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public Student createStudent(Student student) {
		String sql = """
				INSERT INTO student (name,email,age)
				VALUES(?,?,?)
				""";
		int rowAffected = jdbcTemplate.update(sql ,
				student.getName(),student.getEmail(),student.getAge());
		if(rowAffected == 1) {
			System.out.println("Student created successfully");
			return student;
		}
		System.out.println("creation failed");
		return null;
	}

	public Student getStudentById(int id) {
		
		String sql ="""
				SELECT * FROM student 
				WHERE id = ?
				""";
		
		Student studentResp = jdbcTemplate.queryForObject(sql, (rs,rowNum)->{
			Student student = new Student();
			student.setId(rs.getInt("id"));
			student.setName(rs.getString("name"));
			student.setEmail(rs.getString("email"));
			student.setAge(rs.getInt("age"));
			return student;
		}
				,id);
		
		return studentResp;
	}
	
	public List<Student> getAllStudents(){
		String sql = """
				SELECT * FROM student
				""";
		List<Student> students = jdbcTemplate.query(sql, (rs,rowNum)->{
			Student student = new Student();
			student.setId(rs.getInt("id"));
			student.setName(rs.getString("name"));
			student.setEmail(rs.getString("email"));
			student.setAge(rs.getInt("age"));
			return student;
			
		});
		return students;
				
	}

	public Student updateStudent(int id, Student student) {
		String sql = """
				UPDATE student 
				SET name = ?,
				age = ? 
				WHERE id = ?
				""";
		int rowAffected = jdbcTemplate.update(sql,
			student.getName(),student.getAge(), id	);
		
		if(rowAffected==1) {
			System.out.println("update succesffully");
			return student;
		}
		System.out.println("updation failed");
		return null;
		
	}

	public void deleteStudent(int id) {
		String sql = """
				DELETE FROM student WHERE id =?
				""";
		int rowAffe = jdbcTemplate.update(sql,id);
		if(rowAffe==1) {
			System.out.println("student with id "+id+" deleted");
			return;
		}
		System.out.println("deletion failed");
		
	}

}
