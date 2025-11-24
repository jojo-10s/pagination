package com.example.pagination.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Object> handleIllegalArgumentException(IllegalArgumentException ex) {
		return buildErrorResponse(HttpStatus.BAD_REQUEST, "Invalid Parameter", ex.getMessage());
	}

	@ExceptionHandler(InvalidPaginationParameterException.class)
	public ResponseEntity<Object> handleInvalidPaginationParameterException(InvalidPaginationParameterException ex) {
		return buildErrorResponse(HttpStatus.BAD_REQUEST, "Invalid Pagination Parameter", ex.getMessage());
	}

	@ExceptionHandler(ExternalApiException.class)
	public ResponseEntity<Object> handleExternalApiException(ExternalApiException ex) {
		return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "External API unreachable", ex.getMessage());
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<Object> handleGenericException(Exception ex) {
		return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error", "An unexpected error occurred");
	}

	private ResponseEntity<Object> buildErrorResponse(HttpStatus status, String error, String message) {
		Map<String, Object> body = new LinkedHashMap<>();
		body.put("timestamp", LocalDateTime.now());
		body.put("status", status.value());
		body.put("error", error);
		body.put("message", message);

		return new ResponseEntity<>(body, status);
	}
}