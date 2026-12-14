package com.example.studentapi.exception;

import java.time.Instant;
import java.util.List;

public class ErrorResponse {
	private Instant timestamp;
	private int status;
	private String error;
	private String message;
	private String path;
	private List<FieldError> details;

	public ErrorResponse() {
		super();
	}
	public ErrorResponse(Instant timestamp, int status, String error, String message, String path,
			List<FieldError> details) {
		super();
		this.timestamp = timestamp;
		this.status = status;
		this.error = error;
		this.message = message;
		this.path = path;
		this.details = details;
	}
	public Instant getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(Instant timestamp) {
		this.timestamp = timestamp;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getPath() {
		return path;
	}
	public void setPath(String path) {
		this.path = path;
	}
	public List<FieldError> getDetails() {
		return details;
	}
	public void setDetails(List<FieldError> details) {
		this.details = details;
	}
	
}
