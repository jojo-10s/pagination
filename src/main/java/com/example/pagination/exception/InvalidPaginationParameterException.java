package com.example.pagination.exception;

public class InvalidPaginationParameterException extends RuntimeException {
	public InvalidPaginationParameterException(String message) {
		super(message);
	}
}