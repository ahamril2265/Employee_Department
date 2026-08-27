package com.example.Employee_Department.exception;

public class DepartmentNotFoundException extends RuntimeException {
    public DepartmentNotFoundException( String message ){
        super( message );
    }
}