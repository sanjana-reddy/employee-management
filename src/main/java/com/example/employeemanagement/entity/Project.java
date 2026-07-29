package com.example.employeemanagement.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String projectName;

    // This relationship is already mapped by the projects field in the Employee class.
    // Don't create another join table.
    @ManyToMany(mappedBy = "projects")
    private List<Employee> employees;
}
