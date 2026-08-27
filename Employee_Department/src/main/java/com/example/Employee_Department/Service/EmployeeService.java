package com.example.Employee_Department.service;

import com.example.Employee_Department.entity.Employee;
import com.example.Employee_Department.entity.Department;
import com.example.Employee_Department.dto.EmployeeDTO;
import com.example.Employee_Department.repository.EmployeeRepository;
import com.example.Employee_Department.repository.DepartmentRepository;
import com.example.Employee_Department.exception.EmployeeNotFoundException;
import com.example.Employee_Department.exception.DepartmentNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService{
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService ( EmployeeRepository employeeRepository, DepartmentRepository departmentRepository ){
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public List<EmployeeDTO> getAllEmployees(){
        return employeeRepository.findAll().stream().map(this::convertToDTO).toList();
    }

    public EmployeeDTO getEmployeeById( Long id ){
        Employee emp = employeeRepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee Not Found for id: " + id ));

        return convertToDTO(emp);
    }

    public EmployeeDTO createEmployee( EmployeeDTO dto ){
        Department department = departmentRepository.findById( dto.getDepartmentId()).orElseThrow(() -> new EmployeeNotFoundException( "Department Not Found with id: " + dto.getDepartmentId() ));

        Employee emp = convertToEntity(dto, department);
        Employee savedEmp = employeeRepository.save(emp);

        return convertToDTO(savedEmp);

    }

    public List<EmployeeDTO> getEmployeesByDepartment( Long departmentId ){
        List<Employee> emp = employeeRepository.findByDepartmentId( departmentId );

        return emp.stream().map(this::convertToDTO).toList();
    }

    public List<EmployeeDTO> getEmployeesBySalaryGreaterThan( Double salary ){
        List<Employee> emp = employeeRepository.findBySalaryGreaterThan( salary );

        return emp.stream().map(this::convertToDTO).toList();
    }

    private Employee convertToEntity( EmployeeDTO dto , Department department ){

        Employee emp = new Employee();
        emp.setName(dto.getName());
        emp.setEmail(dto.getEmail());
        emp.setSalary(dto.getSalary());
        emp.setDepartment(department);

        return emp;
    }

    private EmployeeDTO convertToDTO( Employee employee ){

        EmployeeDTO dto = new EmployeeDTO();
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setSalary(employee.getSalary());

        if ( employee.getDepartment() != null ){
            dto.setDepartmentId(employee.getDepartment().getId());
        }

        return dto;

    }

    public EmployeeDTO updateEmployee( Long id , EmployeeDTO dto ){
        Employee existingEmp = employeeRepository.findById( id ).orElseThrow( () -> new EmployeeNotFoundException("Employee Not Found with id: " + id ));
        Department existingdept = departmentRepository.findById( dto.getDepartmentId() ).orElseThrow( () -> new DepartmentNotFoundException("Department Not Found with id: " + dto.getDepartmentId() ));
        existingEmp.setName( dto.getName());
        existingEmp.setEmail( dto.getEmail() );
        existingEmp.setSalary( dto.getSalary() );
        existingEmp.setDepartment( existingdept );
        
        Employee savedEmp = employeeRepository.save(existingEmp);
        return convertToDTO(savedEmp);
    }

    public void deleteEmployee( Long id ){
        Employee emp = employeeRepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee Not Found with id: " + id ));
        employeeRepository.delete( emp );
    }
}