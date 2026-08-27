package com.example.Employee_Department.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class EmployeeDTO {
    
    @NotBlank
    private String name;

    @NotBlank
    @Email
    private String email;

    @NotNull
    @Positive
    private Double salary;

    private Long departmentId;
}