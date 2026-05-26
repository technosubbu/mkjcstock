package com.mkjcstock.exception;

public class AuthenticationException extends ApplicationException {
    // Unique version identifier clears the compiler warning
    private static final long serialVersionUID = 3L;

    public AuthenticationException(String msg) { 
        super(msg); 
    }
}