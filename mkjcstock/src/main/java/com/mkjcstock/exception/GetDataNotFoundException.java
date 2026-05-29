package com.mkjcstock.exception;

public class GetDataNotFoundException extends ServiceException {
    public GetDataNotFoundException(String message) {
		super(message);
		
	}
	
    public GetDataNotFoundException(String message, Throwable cause) { // Add this for consistency
        super(message, cause);
    }
}
