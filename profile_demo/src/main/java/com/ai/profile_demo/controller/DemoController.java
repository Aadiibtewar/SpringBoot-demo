package com.ai.profile_demo.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestController
@RequestMapping("api/demo")
public class DemoController {
	
	@Value("${app.welcome.message}")
	
	private String message;
	
	
	@GetMapping("/greet")
	public ResponseEntity<String> greet(){
	
		return ResponseEntity.ok(message);
	}
	
}
