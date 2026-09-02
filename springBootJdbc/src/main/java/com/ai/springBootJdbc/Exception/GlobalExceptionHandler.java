package com.ai.springBootJdbc.Exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.ai.springBootJdbc.dto.ExceptionResponseDto;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ExceptionResponseDto> handleRuntimeException(RuntimeException exception, HttpServletRequest httpServletRequest
			) {
		ExceptionResponseDto responseDto = new ExceptionResponseDto(LocalDateTime.now(),
				HttpStatus.INTERNAL_SERVER_ERROR.value(), 
				HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(), 
				exception.getMessage(),
				httpServletRequest.getRequestURI()
				);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseDto);
	}
	
	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<ExceptionResponseDto> handleStudentNotFoundException(StudentNotFoundException exception,HttpServletRequest httpServletRequest){
		ExceptionResponseDto responseDto = new ExceptionResponseDto(LocalDateTime.now(),
				HttpStatus.NOT_FOUND.value(), 
				HttpStatus.NOT_FOUND.getReasonPhrase(), 
				exception.getMessage(),
				httpServletRequest.getRequestURI()
				);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseDto);
	}
}
