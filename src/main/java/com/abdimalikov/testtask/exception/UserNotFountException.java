package com.abdimalikov.testtask.exception;

public class UserNotFountException extends RuntimeException {
    public UserNotFountException(String message) {
        super(message);
    }

    public UserNotFountException(String message, Throwable cause) {
        super(message, cause);
    }
}
