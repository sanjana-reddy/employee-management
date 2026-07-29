package com.example.employeemanagement.repository;

import com.example.employeemanagement.entity.Project;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByProjectName(String projectName);

    Page<Project> findAll(Pageable pageable);
}