package com.example.Employee_Department.service;

import com.example.Employee_Department.entity.Department;
import com.example.Employee_Department.entity.Employee;
import com.example.Employee_Department.dto.DepartmentDTO;
import com.example.Employee_Department.dto.EmployeeDTO;
import com.example.Employee_Department.repository.DepartmentRepository;

import com.example.Employee_Department.repository.EmployeeRepository;

import com.example.Employee_Department.exception.DepartmentNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.ArrayList;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;

    public DepartmentService ( DepartmentRepository departmentRepository ){
        this.departmentRepository = departmentRepository;
    } 

    public List<DepartmentDTO> getAllDepartments(){
        return departmentRepository.findAll().stream().map(this::convertToDTO).toList();
    }

    public DepartmentDTO getDepartmentById (Long id){
        Department dept = departmentRepository.findById(id).orElseThrow(() -> new DepartmentNotFoundException("Department Not Found with id " + id));

        return convertToDTO(dept);
    }

    public DepartmentDTO createDepartment(DepartmentDTO dto){
        Department dept = convertToEntity(dto);
        Department savedDept = departmentRepository.save(dept);

        return convertToDTO(savedDept);
    }

    @Transactional
    public void deleteDepartment( Long id ){
        Department dept = departmentRepository.findById(id).orElseThrow(() -> new DepartmentNotFoundException("Department not found with id: " + id ));
        departmentRepository.delete(dept);
    }

    public Department convertToEntity( DepartmentDTO dto){
        Department dept = new Department();
        dept.setName(dto.getName());

        return dept;
    }

    private DepartmentDTO convertToDTO( Department department ){
        DepartmentDTO dto = new DepartmentDTO();
        dto.setName(department.getName());
        if (department.getEmployees() != null){
            List<EmployeeDTO> employeeDTOs = department.getEmployees().stream().map(this::convertEmployeeToDTO).toList();
            dto.setEmployees(employeeDTOs);
        }
        else {
            dto.setEmployees(new ArrayList<>());
        }

        return dto;
    }

    private EmployeeDTO convertEmployeeToDTO( Employee employee ){
        EmployeeDTO dto = new EmployeeDTO();
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setSalary(employee.getSalary());

        if ( employee.getDepartment() != null ){
            dto.setDepartmentId(employee.getDepartment().getId());
        }

        return dto;
    }

    public DepartmentDTO updateDepartment( Long id , DepartmentDTO dto ){
       Department existingDept = departmentRepository.findById(id).orElseThrow(() -> new DepartmentNotFoundException("Department Not Found with id " + id));
       existingDept.setName( dto.getName());
       Department saved = departmentRepository.save(existingDept);
       
       return convertToDTO(saved);
    }
}