package com.url_shortener.redirect_service.exception;

import java.time.LocalDateTime;
import java.util.List;

public class ErrorDetails {
	private LocalDateTime timestamp;
	private int status;
	private String error;
	private List<String> message;
	private String path;
	
	public ErrorDetails(LocalDateTime timestamp, int status, String error, List<String> message, String path) {
		super();
		this.timestamp = timestamp;
		this.status = status;
		this.error = error;
		this.message = message;
		this.path = path;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public int getStatus() {
		return status;
	}

	public String getError() {
		return error;
	}

	public List<String> getMessage() {
		return message;
	}

	public String getPath() {
		return path;
	}
	
}
