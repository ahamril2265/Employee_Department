package com.example.Employee_Department.exception;

public class EmployeeNotFoundException extends RuntimeException {
    public EmployeeNotFoundException ( String message ){
        super( message ); 
    }
}