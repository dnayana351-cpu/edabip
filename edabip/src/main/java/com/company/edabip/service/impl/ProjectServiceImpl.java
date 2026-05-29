package com.company.edabip.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.company.edabip.dto.ProjectDTO;
import com.company.edabip.entity.Employee;
import com.company.edabip.entity.Project;
import com.company.edabip.entity.User;
import com.company.edabip.repository.EmployeeRepository;
import com.company.edabip.repository.ProjectRepository;
import com.company.edabip.repository.UserRepository;
import com.company.edabip.service.ProjectService;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private UserRepository userRepository;

    @Override
    public String createProject(ProjectDTO dto) {

        Optional<Employee> optionalEmployee =
                employeeRepository.findById(dto.getEmployeeId());

        if (optionalEmployee.isEmpty()) {
            return "Employee Not Found";
        }

        Project project = new Project();

        project.setName(dto.getName());
        project.setDescription(dto.getDescription());
        project.setStatus(dto.getStatus());

        project.setEmployee(optionalEmployee.get());

        projectRepository.save(project);

        return "Project Created Successfully";
    }

    @Override
    public List<ProjectDTO> getAllProjects() {

        List<Project> list = projectRepository.findAll();

        List<ProjectDTO> result = new ArrayList<>();

        for (Project p : list) {

            ProjectDTO dto = new ProjectDTO();

            dto.setId(p.getId());
            dto.setName(p.getName());
            dto.setDescription(p.getDescription());
            dto.setStatus(p.getStatus());

            dto.setEmployeeId(
                    p.getEmployee().getId());

            result.add(dto);
        }

        return result;
    }

    @Override
    public ProjectDTO getProjectById(Long id) {

        Project p = projectRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Project Not Found"));

        ProjectDTO dto = new ProjectDTO();

        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setDescription(p.getDescription());
        dto.setStatus(p.getStatus());

        dto.setEmployeeId(
                p.getEmployee().getId());

        return dto;
    }

    @Override
    public String updateProject(Long id, ProjectDTO dto) {

        Project p = projectRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Project Not Found"));

        Optional<Employee> optionalEmployee =
                employeeRepository.findById(dto.getEmployeeId());

        if (optionalEmployee.isEmpty()) {
            return "Employee Not Found";
        }

        p.setName(dto.getName());
        p.setDescription(dto.getDescription());
        p.setStatus(dto.getStatus());

        p.setEmployee(optionalEmployee.get());

        projectRepository.save(p);

        return "Project Updated Successfully";
    }

    @Override
    public String deleteProject(Long id) {

        projectRepository.deleteById(id);

        return "Project Deleted Successfully";
    }
    @Override
    public List<ProjectDTO> getMyProjects(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("User Not Found"));

        List<Project> projects =
                projectRepository.findByEmployeeUserId(user.getId());

        List<ProjectDTO> result = new ArrayList<>();

        for (Project p : projects) {

            ProjectDTO dto = new ProjectDTO();

            dto.setId(p.getId());
            dto.setName(p.getName());
            dto.setDescription(p.getDescription());
            dto.setStatus(p.getStatus());

            dto.setEmployeeId(
                    p.getEmployee().getId());

            result.add(dto);
        }

        return result;
    }
}