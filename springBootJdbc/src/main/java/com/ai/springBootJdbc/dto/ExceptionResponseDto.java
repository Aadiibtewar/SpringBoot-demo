package com.ai.springBootJdbc.dto;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

public class ExceptionResponseDto {

	private LocalDateTime timestamp;
	private int statusCode;
	private String error;
	private String message;
	private String method;
	public ExceptionResponseDto(LocalDateTime timestamp, int statusCode, String error, String message, String method) {
		super();
		this.timestamp = timestamp;
		this.statusCode = statusCode;
		this.error = error;
		this.message = message;
		this.method = method;
	}
	
	
}
