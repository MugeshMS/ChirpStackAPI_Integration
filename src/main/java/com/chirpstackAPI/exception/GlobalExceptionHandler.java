package com.chirpstackAPI.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationErrors(
	        MethodArgumentNotValidException ex) {

	    Map<String, String> errors = new HashMap<>();

	    ex.getBindingResult()
	    .getFieldErrors()
	    .forEach(
	    error ->errors.put(error.getField(), error.getDefaultMessage())
	    );

	    return ResponseEntity.badRequest().body(errors);
	}
	@ExceptionHandler(ChirpStackException.class)
	public ResponseEntity<Map<String, Object>> handleChirpStackError(
	        ChirpStackException ex) {

	    Map<String, Object> error = new HashMap<>();
	    error.put("source", "ChirpStack");
	    error.put("message", ex.getMessage());

	    return ResponseEntity.status(ex.getStatus()).body(error);
	}



}
