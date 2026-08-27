package com.example.Employee_Department.repository;

import com.example.Employee_Department.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository< Department, Long > {
    
}