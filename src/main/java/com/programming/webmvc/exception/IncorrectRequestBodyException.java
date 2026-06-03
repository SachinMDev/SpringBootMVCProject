package com.programming.webmvc.exception;

public class IncorrectRequestBodyException extends Exception {

    public IncorrectRequestBodyException(String message){
        super(message);
    }
}
