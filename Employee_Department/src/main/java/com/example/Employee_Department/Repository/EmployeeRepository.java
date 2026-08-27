package com.example.Employee_Department.repository;

import com.example.Employee_Department.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmployeeRepository extends JpaRepository < Employee, Long >{
    List<Employee> findByDepartmentId( Long DepartmentID );

    List<Employee> findBySalaryGreaterThan( Double salary );

    @Query( "SELECT e FROM Employee e WHERE LOWER( e.name ) LIKE LOWER( CONCAT( '%', :keyword, '%' ) ) " )
    List<Employee> searchByNamekeyword( @Param("keyword") String keyword );
}