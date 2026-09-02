package com.ai.hibernate_internal_demo.exception;

import java.time.LocalDateTime;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.ai.hibernate_internal_demo.dto.ExceptionResponseDto;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ExceptionResponseDto> handleDataIntegrity(DataIntegrityViolationException exception,HttpServletRequest request){
		
		ExceptionResponseDto responseDto = new ExceptionResponseDto(
				LocalDateTime.now(), 
				HttpStatus.CONFLICT.value(),
				HttpStatus.CONFLICT.getReasonPhrase(),
				"Email or Phone already exist",
				request.getRequestURI()
				);
		return ResponseEntity
				.status(HttpStatus.CONFLICT)
				.body(responseDto);
	}
	
	public ResponseEntity<ExceptionResponseDto>
	handleEmployeeNotFoundException(EmployeeNotFoundException employeeNotFoundException 
			,HttpServletRequest httpServletRequest){
		
		ExceptionResponseDto responseDto = new ExceptionResponseDto(LocalDateTime.now(),
				HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND.getReasonPhrase(), 
				employeeNotFoundException.getMessage(),
				httpServletRequest.getRequestURI());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseDto);
		
	}
	
}
