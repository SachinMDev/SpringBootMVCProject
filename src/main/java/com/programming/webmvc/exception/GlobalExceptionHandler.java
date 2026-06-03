package com.programming.webmvc.exception;

import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApplicationException.class)
    public ResponseEntity<?> AppException(Exception e){
        return new ResponseEntity<>(e.toString(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(DepartmentNotFoundException.class)
    public ResponseEntity<?> DeparatmentNotFoundException(Exception e){
        return new ResponseEntity<>(e.toString(),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(IncorrectRequestBodyException.class)
    public ResponseEntity<?> requestbody(Exception e){
        return new ResponseEntity<>(e.toString(),HttpStatus.BAD_REQUEST);
    }
}
