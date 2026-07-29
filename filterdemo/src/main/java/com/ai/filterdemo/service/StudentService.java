package com.ai.filterdemo.service;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ai.filterdemo.dto.StudentDTO;

@Service
public class StudentService {

	private Map<Integer, StudentDTO> map = new HashMap<Integer, StudentDTO>();
	
	public StudentDTO createStudent(StudentDTO dto) {
		
		map.put(dto.getId(), dto);
		
		System.out.println("Student created");
		
		return dto;
	}

}

