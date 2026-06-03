package com.programming.webmvc.exception;


public class DepartmentNotFoundException extends Exception {

    public DepartmentNotFoundException(String id){
        super("Department not found with id : "+id);
    }

}
