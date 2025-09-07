package com.example.demo;

import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = MissingServletRequestParameterException.class)
    public ResponseEntity<Error> handleParameterMissingException(MissingServletRequestParameterException exception) {
        return ResponseEntity.badRequest().body(new Error(exception.getMessage()));
    }

    @ExceptionHandler(value = BadRequestException.class)
    public ResponseEntity<Error> handleBadRequest(BadRequestException exception) {
        return ResponseEntity.badRequest().body(new Error(exception.getMessage()));
    }

}

class Error {
    private String message;

    public Error(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
