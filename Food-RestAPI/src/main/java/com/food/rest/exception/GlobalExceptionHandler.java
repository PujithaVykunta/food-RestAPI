package com.food.rest.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice //@Controller+@ResponseBody
public class GlobalExceptionHandler {

	@ExceptionHandler(FoodNotFoundException.class)
	public ResponseEntity<String>handleException(Exception ex){
		return ResponseEntity.
				status(HttpStatus.NOT_FOUND).body(ex.getMessage());
	}
	@ExceptionHandler(Exception.class)
	public ResponseEntity<String>handleOtherException(Exception ex){
		return ResponseEntity.
				status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
	}
}
