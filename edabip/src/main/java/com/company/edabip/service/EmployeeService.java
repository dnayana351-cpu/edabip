package com.company.edabip.service;

import java.util.List;

import com.company.edabip.dto.EmployeeDTO;

public interface EmployeeService {

    String addEmployee(EmployeeDTO employeeDTO);

    List<EmployeeDTO> getAllEmployees();

    EmployeeDTO getEmployeeById(Long id);

    String updateEmployee(Long id, EmployeeDTO employeeDTO);

    String deleteEmployee(Long id);

    EmployeeDTO getMyProfile(String username);
    
    
    

}