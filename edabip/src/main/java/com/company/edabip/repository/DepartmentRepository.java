package com.company.edabip.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.edabip.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}