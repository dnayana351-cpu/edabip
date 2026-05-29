package com.company.edabip.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.company.edabip.dto.ProjectDTO;
import com.company.edabip.service.ProjectService;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @PostMapping
    public String createProject(@RequestBody ProjectDTO dto) {
        return projectService.createProject(dto);
    }

    @GetMapping
    public List<ProjectDTO> getAllProjects() {
        return projectService.getAllProjects();
    }

    @GetMapping("/{id}")
    public ProjectDTO getProjectById(@PathVariable Long id) {
        return projectService.getProjectById(id);
    }

    @PutMapping("/{id}")
    public String updateProject(@PathVariable Long id,
                                @RequestBody ProjectDTO dto) {
        return projectService.updateProject(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteProject(@PathVariable Long id) {
        return projectService.deleteProject(id);
    }
    @GetMapping("/my")
    public List<ProjectDTO> getMyProjects(
            Authentication authentication) {

        return projectService.getMyProjects(
                authentication.getName());
    }
}