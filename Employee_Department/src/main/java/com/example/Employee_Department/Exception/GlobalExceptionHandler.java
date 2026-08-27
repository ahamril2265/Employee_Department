package com.example.Employee_Department.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleEmployeeNotFound( EmployeeNotFoundException ex ){
        return buildResponse( ex.getMessage(), HttpStatus.NOT_FOUND );
    }

    @ExceptionHandler(DepartmentNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleDepartmentNotFound( DepartmentNotFoundException ex ){
        return buildResponse( ex.getMessage(), HttpStatus.NOT_FOUND );
    }

    private ResponseEntity<Map<String, Object>> buildResponse( String message, HttpStatus status ){
        Map<String, Object> body = new HashMap<>();
        body.put("Timestamp:", LocalDateTime.now());
        body.put("status", status.value());
        body.put("message", message );
        return new ResponseEntity<>( body, status );
    }
}