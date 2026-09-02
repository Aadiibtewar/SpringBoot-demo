	package com.ai.hibernate_internal_demo.dto;
	
	import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
	
	@Data
	@AllArgsConstructor
	public class ExceptionResponseDto {
	
		private LocalDateTime timeStamp;
		private int statusCode;
		private String error;
		private String message;
		private String path;
		
	}
