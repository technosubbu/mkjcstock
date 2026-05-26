package com.mkjcstock.exception;

// 1. Base Enterprise Exception
public class ApplicationException extends RuntimeException {
    // Unique version identifier for serialization safety
    private static final long serialVersionUID = 1L;

    public ApplicationException(String message) { 
        super(message); 
    }
    public ApplicationException(String message, Throwable cause) { 
        super(message, cause); 
    }
}

// 2. Specific Domain Failure Exception


// 3. Domain Authentication Exception

