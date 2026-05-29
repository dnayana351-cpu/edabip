package com.company.edabip.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.edabip.entity.Employee;

public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {

    long countByDepartmentId(Long departmentId);

    Optional<Employee> findByEmail(String email);
    

    Optional<Employee> findByUserId(Long userId);

}