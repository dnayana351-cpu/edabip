package com.company.edabip.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.company.edabip.dto.DepartmentDTO;
import com.company.edabip.service.DepartmentService;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PostMapping
    public String createDepartment(
            @RequestBody DepartmentDTO departmentDTO) {

        return departmentService
                .createDepartment(departmentDTO);
    }

    @GetMapping
    public List<DepartmentDTO> getAllDepartments() {

        return departmentService.getAllDepartments();
    }

    @GetMapping("/{id}")
    public DepartmentDTO getDepartmentById(
            @PathVariable Long id) {

        return departmentService.getDepartmentById(id);
    }

    @PutMapping("/{id}")
    public String updateDepartment(
            @PathVariable Long id,
            @RequestBody DepartmentDTO departmentDTO) {

        return departmentService.updateDepartment(
                id,
                departmentDTO);
    }

    @DeleteMapping("/{id}")
    public String deleteDepartment(
            @PathVariable Long id) {

        return departmentService.deleteDepartment(id);
    }
    @GetMapping("/stats/{id}")
    public DepartmentDTO getDepartmentStatistics(
            @PathVariable Long id) {

        return departmentService
                .getDepartmentStatistics(id);
    }

}