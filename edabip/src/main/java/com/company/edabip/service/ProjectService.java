package com.company.edabip.service;

import java.util.List;
import com.company.edabip.dto.ProjectDTO;

public interface ProjectService {

    String createProject(ProjectDTO dto);

    List<ProjectDTO> getAllProjects();

    ProjectDTO getProjectById(Long id);

    String updateProject(Long id, ProjectDTO dto);

    String deleteProject(Long id);
    
    List<ProjectDTO> getMyProjects(String username);
}