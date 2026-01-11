package com.DTO;

import lombok.Data;

@Data
public class ApiResponse<T> {

	private String message;
	private boolean success;
	private T data;
	
	public ApiResponse(boolean success, String message, T data) {
		super();
		this.message = message;
		this.success = success;
		this.data = data;
	}
	
	
}
