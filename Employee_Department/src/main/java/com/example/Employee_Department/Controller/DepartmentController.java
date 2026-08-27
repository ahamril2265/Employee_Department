package com.example.Employee_Department.Controller;

import com.example.Employee_Department.dto.DepartmentDTO;
import com.example.Employee_Department.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    private final DepartmentService departmentService;
    
    public DepartmentController( DepartmentService departmentService ){
        this.departmentService = departmentService;
    }

    @GetMapping
    public List<DepartmentDTO> getAllDepartments(){
        return departmentService.getAllDepartments();
    }

    @GetMapping("/{id}")
    public DepartmentDTO getDepartmentById( @PathVariable Long id ){
        return departmentService.getDepartmentById(id);
    }

    @PostMapping
    public ResponseEntity<DepartmentDTO> createDepartment( @Valid @RequestBody DepartmentDTO dto ){
        DepartmentDTO newDept = departmentService.createDepartment(dto);
        return ResponseEntity.status( HttpStatus.CREATED ).body( newDept );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartment( @PathVariable Long id ){
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public DepartmentDTO updateDepartment( @PathVariable Long id , @Valid @RequestBody DepartmentDTO dto ){
        return departmentService.updateDepartment( id, dto );
    }
}