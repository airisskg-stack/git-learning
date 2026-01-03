package com.abdimalikov.testtask.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class UserExceptionHandler {

    @ExceptionHandler(value = {UserNotFountException.class})
    public ResponseEntity<UserException> handleUserNotFountException(UserNotFountException userNotFountException){
        UserException userException = new UserException(
        userNotFountException.getMessage(),
        userNotFountException.getCause(),
        HttpStatus.NOT_FOUND
        );
        return new  ResponseEntity<>(userException,HttpStatus.NOT_FOUND);
    }

@ExceptionHandler(value = {UserEmailExistingException.class})
    public ResponseEntity<UserException> handleUserEmailExistingException(UserEmailExistingException userEmailExistingException){
        UserException userException= new UserException(
                userEmailExistingException.getMessage(),
                userEmailExistingException.getCause(),
                HttpStatus.CONFLICT
        );
        return new ResponseEntity<>(userException,HttpStatus.CONFLICT);
}

}
