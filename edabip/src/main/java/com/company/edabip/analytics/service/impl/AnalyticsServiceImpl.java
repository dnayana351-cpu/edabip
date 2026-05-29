package com.company.edabip.analytics.service.impl;

import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.company.edabip.analytics.dto.DashboardStatsDTO;
import com.company.edabip.analytics.dto.DepartmentAnalyticsDTO;
import com.company.edabip.analytics.dto.EmployeePerformanceDTO;
import com.company.edabip.analytics.dto.MonthlyStatsDTO;
import com.company.edabip.analytics.service.AnalyticsService;
import com.company.edabip.entity.Department;
import com.company.edabip.entity.Employee;
import com.company.edabip.entity.Project;
import com.company.edabip.entity.Task;
import com.company.edabip.repository.DepartmentRepository;
import com.company.edabip.repository.EmployeeRepository;
import com.company.edabip.repository.ProjectRepository;
import com.company.edabip.repository.TaskRepository;

@Service
public class AnalyticsServiceImpl implements AnalyticsService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private TaskRepository taskRepository;

    // DASHBOARD
    @Override
    public DashboardStatsDTO getDashboardStats() {

        DashboardStatsDTO dto = new DashboardStatsDTO();

        dto.setTotalEmployees(employeeRepository.count());
        dto.setTotalDepartments(departmentRepository.count());
        dto.setTotalProjects(projectRepository.count());
        dto.setTotalTasks(taskRepository.count());

        return dto;
    }

    // EMPLOYEE PERFORMANCE
    @Override
    public List<EmployeePerformanceDTO> getEmployeePerformance() {

        List<Employee> employees = employeeRepository.findAll();
        List<Task> tasks = taskRepository.findAll();

        return employees.stream().map(employee -> {

            EmployeePerformanceDTO dto = new EmployeePerformanceDTO();

            dto.setEmployeeId(employee.getId());
            dto.setEmployeeName(employee.getFirstName() + " " + employee.getLastName());

            long totalTasks = tasks.stream()
                    .filter(t -> t.getEmployee() != null &&
                            t.getEmployee().getId().equals(employee.getId()))
                    .count();

            long completedTasks = tasks.stream()
                    .filter(t -> t.getEmployee() != null &&
                            t.getEmployee().getId().equals(employee.getId()))
                    .filter(t -> "COMPLETED".equalsIgnoreCase(t.getStatus()))
                    .count();

            long pendingTasks = tasks.stream()
                    .filter(t -> t.getEmployee() != null &&
                            t.getEmployee().getId().equals(employee.getId()))
                    .filter(t -> "PENDING".equalsIgnoreCase(t.getStatus())
                            || "IN_PROGRESS".equalsIgnoreCase(t.getStatus()))
                    .count();

            dto.setTotalTasks((int) totalTasks);
            dto.setCompletedTasks((int) completedTasks);
            dto.setPendingTasks((int) pendingTasks);

            return dto;
        }).toList();
    }
    //Department Analytics
    @Override
    public List<DepartmentAnalyticsDTO> getDepartmentAnalytics() {

        List<Department> departments = departmentRepository.findAll();
        List<Employee> employees = employeeRepository.findAll();
        List<Task> tasks = taskRepository.findAll();
        List<Project> projects = projectRepository.findAll();

        return departments.stream().map(department -> {

            DepartmentAnalyticsDTO dto = new DepartmentAnalyticsDTO();

            dto.setDepartmentId(department.getId());
            dto.setDepartmentName(department.getName());

            long employeeCount = employees.stream()
                    .filter(e -> e.getDepartment() != null &&
                            e.getDepartment().getId().equals(department.getId()))
                    .count();

            long projectCount = projects.stream()
                    .filter(p -> p.getEmployee() != null &&
                            p.getEmployee().getDepartment() != null &&
                            p.getEmployee().getDepartment().getId().equals(department.getId()))
                    .count();

            long completedTasks = tasks.stream()
                    .filter(t -> t.getEmployee() != null &&
                            t.getEmployee().getDepartment() != null &&
                            t.getEmployee().getDepartment().getId().equals(department.getId()))
                    .filter(t -> "COMPLETED".equalsIgnoreCase(t.getStatus()))
                    .count();

            long pendingTasks = tasks.stream()
                    .filter(t -> t.getEmployee() != null &&
                            t.getEmployee().getDepartment() != null &&
                            t.getEmployee().getDepartment().getId().equals(department.getId()))
                    .filter(t -> !"COMPLETED".equalsIgnoreCase(t.getStatus()))
                    .count();

            dto.setEmployeeCount((int) employeeCount);
            dto.setProjectCount((int) projectCount);
            dto.setCompletedTasks((int) completedTasks);
            dto.setPendingTasks((int) pendingTasks);

            return dto;
        }).toList();
    }
    //Montly statistics

    @Override
    public MonthlyStatsDTO getMonthlyStats() {

        List<Task> tasks = taskRepository.findAll();
        List<Project> projects = projectRepository.findAll();

        int currentMonth = LocalDate.now().getMonthValue();

        long tasksCreated = tasks.stream()
                .filter(t -> t.getCreatedDate() != null &&
                        t.getCreatedDate().getMonthValue() == currentMonth)
                .count();

        long tasksCompleted = tasks.stream()
                .filter(t -> t.getCreatedDate() != null &&
                        t.getCreatedDate().getMonthValue() == currentMonth)
                .filter(t -> "COMPLETED".equalsIgnoreCase(t.getStatus()))
                .count();

        long projectsCreated = projects.size(); // or apply date if you have createdDate

        MonthlyStatsDTO dto = new MonthlyStatsDTO();

        dto.setMonth(LocalDate.now().getMonth().toString());
        dto.setTasksCreated((int) tasksCreated);
        dto.setTasksCompleted((int) tasksCompleted);
        dto.setProjectsCreated((int) projectsCreated);

        return dto;
    }
}
