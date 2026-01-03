package com.abdimalikov.testtask.exception;

public class UserEmailExistingException extends RuntimeException {
    public UserEmailExistingException(String message) {
        super(message);
    }

    public UserEmailExistingException(String message, Throwable cause) {
        super(message, cause);
    }
}

