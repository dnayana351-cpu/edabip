package com.company.edabip.service;

import java.util.List;

import com.company.edabip.dto.DepartmentDTO;

public interface DepartmentService {

    String createDepartment(
            DepartmentDTO departmentDTO);

    List<DepartmentDTO> getAllDepartments();

    DepartmentDTO getDepartmentById(Long id);

    String updateDepartment(
            Long id,
            DepartmentDTO departmentDTO);

    String deleteDepartment(Long id);
    
    DepartmentDTO getDepartmentStatistics(Long id);

}