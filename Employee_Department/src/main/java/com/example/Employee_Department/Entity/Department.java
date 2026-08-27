package com.example.Employee_Department.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table( name = "department")
@Data
public class Department{

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private long id;
    private String name;
    
    @OneToMany ( mappedBy = "department" )
    private List<Employee> employees;
}