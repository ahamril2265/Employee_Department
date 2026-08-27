package com.example.Employee_Department.dto;

import lombok.Data;
import java.util.List;

@Data
public class DepartmentDTO {

    private String name;

    private List<EmployeeDTO> employees;
}