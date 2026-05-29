package com.company.edabip.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.company.edabip.dto.DepartmentDTO;
import com.company.edabip.entity.Department;
import com.company.edabip.repository.DepartmentRepository;
import com.company.edabip.service.DepartmentService;

import com.company.edabip.repository.EmployeeRepository;

@Service
public class DepartmentServiceImpl
        implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;
     
    @Autowired
    private EmployeeRepository employeeRepository;
    @Override
    public String createDepartment(
            DepartmentDTO departmentDTO) {

        Department department = new Department();

        department.setName(departmentDTO.getName());

        department.setDescription(
                departmentDTO.getDescription());

        departmentRepository.save(department);

        return "Department Created Successfully";
    }

    @Override
    public List<DepartmentDTO> getAllDepartments() {

        List<Department> departments =
                departmentRepository.findAll();

        List<DepartmentDTO> dtoList =
                new ArrayList<>();

        for (Department department : departments) {

            DepartmentDTO dto = new DepartmentDTO();

            dto.setName(department.getName());

            dto.setDescription(
                    department.getDescription());

            dtoList.add(dto);
        }

        return dtoList;
    }

    @Override
    public DepartmentDTO getDepartmentById(Long id) {

        Department department =
                departmentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Department Not Found"));

        DepartmentDTO dto = new DepartmentDTO();

        dto.setName(department.getName());

        dto.setDescription(
                department.getDescription());

        return dto;
    }

    @Override
    public String updateDepartment(
            Long id,
            DepartmentDTO departmentDTO) {

        Department department =
                departmentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Department Not Found"));

        department.setName(
                departmentDTO.getName());

        department.setDescription(
                departmentDTO.getDescription());

        departmentRepository.save(department);

        return "Department Updated Successfully";
    }

    @Override
    public String deleteDepartment(Long id) {

        departmentRepository.deleteById(id);

        return "Department Deleted Successfully";
    }
    
    @Override
    public DepartmentDTO getDepartmentStatistics(Long id) {

        Department department =
                departmentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Department Not Found"));

        long employeeCount =
                employeeRepository.countByDepartmentId(id);

        DepartmentDTO dto = new DepartmentDTO();

        dto.setName(department.getName());

        dto.setDescription(department.getDescription());

        dto.setTotalEmployees(employeeCount);

        return dto;
    }

}