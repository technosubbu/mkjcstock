package com.mkjcstock.exception;

public class ServiceException extends Exception { // Checked exception
    public ServiceException(String message) {
        super(message);
    }
    public ServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
