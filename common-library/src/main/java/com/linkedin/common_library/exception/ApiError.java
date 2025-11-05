package com.linkedin.common_library.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.Data;

@Data
public class ApiError {

	private LocalDateTime timeStamp;
	private String error;
	private HttpStatus httpStatus;
		
	public ApiError(LocalDateTime timeStamp) {
		super();
		this.timeStamp = timeStamp;
	}

	public ApiError(String error, HttpStatus httpStatus) {
		super();
		this.timeStamp = LocalDateTime.now();
		this.error = error;
		this.httpStatus = httpStatus;
	}
	
	
}
