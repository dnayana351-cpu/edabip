package com.company.edabip.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.company.edabip.dto.EmployeeDTO;
import com.company.edabip.entity.Department;
import com.company.edabip.entity.Employee;
import com.company.edabip.entity.User;
import com.company.edabip.repository.DepartmentRepository;
import com.company.edabip.repository.EmployeeRepository;
import com.company.edabip.repository.UserRepository;
import com.company.edabip.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public String addEmployee(EmployeeDTO employeeDTO) {

        Optional<Department> optionalDepartment =
                departmentRepository.findById(
                        employeeDTO.getDepartmentId());

        if (optionalDepartment.isEmpty()) {

            return "Department Not Found";
        }

        Optional<User> optionalUser =
                userRepository.findById(
                        employeeDTO.getUserId());

        if (optionalUser.isEmpty()) {

            return "User Not Found";
        }

        Employee employee = new Employee();

        employee.setFirstName(
                employeeDTO.getFirstName());

        employee.setLastName(
                employeeDTO.getLastName());

        employee.setEmail(
                employeeDTO.getEmail());

        employee.setDepartment(
                optionalDepartment.get());

        employee.setUser(
                optionalUser.get());

        employeeRepository.save(employee);

        return "Employee Added Successfully";
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {

        List<Employee> employees =
                employeeRepository.findAll();

        List<EmployeeDTO> employeeDTOList =
                new ArrayList<>();

        for (Employee employee : employees) {

            EmployeeDTO dto = new EmployeeDTO();

            dto.setFirstName(
                    employee.getFirstName());

            dto.setLastName(
                    employee.getLastName());

            dto.setEmail(
                    employee.getEmail());

            dto.setDepartmentId(
                    employee.getDepartment().getId());

            dto.setUserId(
                    employee.getUser().getId());

            employeeDTOList.add(dto);
        }

        return employeeDTOList;
    }

    @Override
    public EmployeeDTO getEmployeeById(Long id) {

        Optional<Employee> optionalEmployee =
                employeeRepository.findById(id);

        if (optionalEmployee.isEmpty()) {

            return null;
        }

        Employee employee = optionalEmployee.get();

        EmployeeDTO dto = new EmployeeDTO();

        dto.setFirstName(
                employee.getFirstName());

        dto.setLastName(
                employee.getLastName());

        dto.setEmail(
                employee.getEmail());

        dto.setDepartmentId(
                employee.getDepartment().getId());

        dto.setUserId(
                employee.getUser().getId());

        return dto;
    }

    @Override
    public String updateEmployee(
            Long id,
            EmployeeDTO employeeDTO) {

        Optional<Employee> optionalEmployee =
                employeeRepository.findById(id);

        if (optionalEmployee.isEmpty()) {

            return "Employee Not Found";
        }

        Optional<Department> optionalDepartment =
                departmentRepository.findById(
                        employeeDTO.getDepartmentId());

        if (optionalDepartment.isEmpty()) {

            return "Department Not Found";
        }

        Optional<User> optionalUser =
                userRepository.findById(
                        employeeDTO.getUserId());

        if (optionalUser.isEmpty()) {

            return "User Not Found";
        }

        Employee employee = optionalEmployee.get();

        employee.setFirstName(
                employeeDTO.getFirstName());

        employee.setLastName(
                employeeDTO.getLastName());

        employee.setEmail(
                employeeDTO.getEmail());

        employee.setDepartment(
                optionalDepartment.get());

        employee.setUser(
                optionalUser.get());

        employeeRepository.save(employee);

        return "Employee Updated Successfully";
    }

    @Override
    public String deleteEmployee(Long id) {

        employeeRepository.deleteById(id);

        return "Employee Deleted Successfully";
    }

    @Override
    public EmployeeDTO getMyProfile(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("User Not Found"));

        Employee employee = employeeRepository
                .findByUserId(user.getId())
                .orElseThrow(() ->
                        new RuntimeException("Employee Not Found"));

        EmployeeDTO dto = new EmployeeDTO();

        dto.setFirstName(
                employee.getFirstName());

        dto.setLastName(
                employee.getLastName());

        dto.setEmail(
                employee.getEmail());

        dto.setDepartmentId(
                employee.getDepartment().getId());

        dto.setUserId(
                employee.getUser().getId());

        return dto;
    }
}