package com.abdimalikov.testtask.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;


public class UserException {
    private  String massage;
    private Throwable throwable;
    private HttpStatus httpStatus;
    public UserException(String massage, Throwable throwable, HttpStatus httpStatus) {
        this.massage = massage;
        this.throwable = throwable;
        this.httpStatus = httpStatus;
    }

    public String getMassage() {
        return massage;
    }

    public void setMassage(String massage) {
        this.massage = massage;
    }

    public Throwable getThrowable() {
        return throwable;
    }

    public void setThrowable(Throwable throwable) {
        this.throwable = throwable;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(HttpStatus httpStatus) {
        this.httpStatus = httpStatus;
    }
}
