package com.mkjcstock.exception;

public class DatabaseConnectionException extends ApplicationException {
    // Unique version identifier clears the compiler warning
    private static final long serialVersionUID = 2L;

    public DatabaseConnectionException(String msg, Throwable cause) { 
        super(msg, cause); 
    }
}
