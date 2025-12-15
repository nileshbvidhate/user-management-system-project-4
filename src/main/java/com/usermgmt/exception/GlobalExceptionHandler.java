package com.usermgmt.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.usermgmt.dto.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ResourceNotFoundException .class)
	public ResponseEntity<ApiResponse<Object>> handleResourceNotFound(ResourceNotFoundException e){
		
		ApiResponse<Object> response = new ApiResponse<>();
		
		response.setStatus(HttpStatus.NOT_FOUND.value());
		response.setMessage(e.getMessage());
		response.setData(null);
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}
	
	@ExceptionHandler(BadCredentialsException.class)
	public ResponseEntity<ApiResponse<Object>> handleBadCredentials(BadCredentialsException e)
	{
		ApiResponse<Object> response = new ApiResponse<>();
		
		response.setStatus(HttpStatus.UNAUTHORIZED.value());
		response.setMessage(e.getMessage());
		response.setData(null);
		
	    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
		
	}
}
