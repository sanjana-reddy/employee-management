package com.example.employeemanagement.repository;

import com.example.employeemanagement.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findByName(String name);

    Employee findByEmail(String email);

    List<Employee> findBySalaryGreaterThan(Double salary);

    List<Employee> findByDepartmentDepartmentName(String departmentName);

    Page<Employee> findAll(Pageable pageable);
}