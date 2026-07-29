package com.example.employeemanagement.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @Email
    private String email;

    @NotNull
    private Double salary;


    //One-to-One (Employee ↔ Address)
    @OneToOne(cascade = CascadeType.ALL)
    //cascade: Whatever operation I perform on Employee, perform the same on Address.
    @JoinColumn(name = "address_id")
    private Address address;


    //Many-to-One (Employee → Department)
    @ManyToOne
    //Tells hibernate: Create a foreign key column  department_id in the Employee table
    @JoinColumn(name = "department_id")
    @JsonBackReference
    private Department department;

    //Many-to-Many (Employee ↔ Project)
    @ManyToMany(cascade = {
            CascadeType.MERGE,
            CascadeType.REFRESH
    })
    //Whatever operation I perform on Employee, perform same on Project.
    @JoinTable(
            name = "employee_project", //creates a junction (mapping) table  employee_project.
            joinColumns = @JoinColumn(name = "employee_id"),//creates employee_id foreign key in junction table.
            inverseJoinColumns = @JoinColumn(name = "project_id") //creates the project_id foreign key,
    )
    private List<Project> projects; //stores all projects assigned to an employee.
}
