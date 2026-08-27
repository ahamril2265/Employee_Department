package com.example.Employee_Department.controller;

import com.example.Employee_Department.dto.EmployeeDTO;
import com.example.Employee_Department.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController( EmployeeService employeeService ){
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<EmployeeDTO> getAllEmployees(){
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{id}")
    public EmployeeDTO getEmployeeById( @PathVariable Long id ){
        return employeeService.getEmployeeById(id);
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> createEmployee( @Valid @RequestBody EmployeeDTO dto ){
        EmployeeDTO newemp = employeeService.createEmployee(dto);
        return ResponseEntity.status( HttpStatus.CREATED ).body( newemp );
    }

    @GetMapping("/department/{departmentId}")
    public List<EmployeeDTO> getEmployeesByDepartment( @PathVariable Long departmentId ){
        return employeeService.getEmployeesByDepartment(departmentId);

    }

    @GetMapping("/search")
    public List<EmployeeDTO> getEmployeesBySalary( @RequestParam Double minSalary){
        return employeeService.getEmployeesBySalaryGreaterThan( minSalary );
    }

    @PutMapping("/{id}")
    public EmployeeDTO updateEmployee( @PathVariable Long id, @Valid @RequestBody EmployeeDTO dto){
        return employeeService.updateEmployee(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee( @PathVariable Long id ){
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}