package com.mkjcstock.exception;

public class DuplicateEntryException extends ServiceException {
    public DuplicateEntryException(String message) {
        super(message);
    }
    public DuplicateEntryException(String message, Throwable cause) { // Add this for consistency
        super(message, cause);
    }
}
