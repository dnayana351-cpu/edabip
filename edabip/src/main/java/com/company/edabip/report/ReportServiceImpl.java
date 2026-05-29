package com.company.edabip.report;

import com.company.edabip.entity.Employee;
import com.company.edabip.entity.Project;
import com.company.edabip.entity.Task;
import com.company.edabip.repository.EmployeeRepository;
import com.company.edabip.repository.ProjectRepository;
import com.company.edabip.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private ProjectRepository projectRepository;

    @Override
    public List<TaskReportDTO> getTaskReport(Long employeeId, Long projectId, String status) {

        List<Task> tasks = taskRepository.findAll();

        return tasks.stream()

                // FILTERS
                .filter(t -> employeeId == null ||
                        (t.getEmployee() != null && t.getEmployee().getId().equals(employeeId)))

                .filter(t -> projectId == null ||
                        (t.getProject() != null && t.getProject().getId().equals(projectId)))

                .filter(t -> status == null ||
                        t.getStatus().equalsIgnoreCase(status))

                // MAP TO DTO
                .map(t -> {

                    TaskReportDTO dto = new TaskReportDTO();

                    dto.setTaskId(t.getId());
                    dto.setTaskTitle(t.getTitle());
                    dto.setStatus(t.getStatus());

                    // SAFE NULL HANDLING (THIS FIXES YOUR ISSUE)
                    dto.setEmployeeName(
                            t.getEmployee() != null
                                    ? t.getEmployee().getFirstName()
                                    : "N/A"
                    );

                    dto.setProjectName(
                            t.getProject() != null
                                    ? t.getProject().getName()
                                    : "N/A"
                    );

                    return dto;
                })
                .collect(Collectors.toList());
    }
    @Override
    public List<EmployeeReportDTO> getEmployeeReport() {

        List<Employee> employees = employeeRepository.findAll();
        List<Task> tasks = taskRepository.findAll();

        return employees.stream().map(e -> {

            EmployeeReportDTO dto = new EmployeeReportDTO();

            dto.setEmployeeId(e.getId());
            dto.setEmployeeName(e.getFirstName() + " " + e.getLastName());

            dto.setDepartmentName(
                    e.getDepartment() != null ? e.getDepartment().getName() : "N/A"
            );

            long totalTasks = tasks.stream()
                    .filter(t -> t.getEmployee() != null &&
                            t.getEmployee().getId().equals(e.getId()))
                    .count();

            long completedTasks = tasks.stream()
                    .filter(t -> t.getEmployee() != null &&
                            t.getEmployee().getId().equals(e.getId()))
                    .filter(t -> "COMPLETED".equalsIgnoreCase(t.getStatus()))
                    .count();

            dto.setTotalTasks(totalTasks);
            dto.setCompletedTasks(completedTasks);

            return dto;
        }).toList();
    }
    @Override
    public List<ProjectReportDTO> getProjectReport() {

        List<Project> projects = projectRepository.findAll();
        List<Task> tasks = taskRepository.findAll();

        return projects.stream().map(p -> {

            ProjectReportDTO dto = new ProjectReportDTO();

            dto.setProjectId(p.getId());
            dto.setProjectName(p.getName());
            dto.setStatus(p.getStatus());

            long taskCount = tasks.stream()
                    .filter(t -> t.getProject() != null &&
                            t.getProject().getId().equals(p.getId()))
                    .count();

            dto.setTotalTasks(taskCount);

            return dto;
        }).toList();
    }
}