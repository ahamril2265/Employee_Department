package com.example.Employee_Department.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table ( name = "Employee")
@Data
public class Employee {
    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY)
    private long id;
    
    private String name;
    private String email;
    private double salary;

    @ManyToOne
    @JoinColumn( name = "department_id")
    private Department department;
}