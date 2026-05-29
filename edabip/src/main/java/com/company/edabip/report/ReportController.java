package com.company.edabip.report;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/tasks")
    public List<TaskReportDTO> getTaskReport(
            @RequestParam(required = false) Long employeeId,
            @RequestParam(required = false) Long projectId,
            @RequestParam(required = false) String status
    ) {

        return reportService.getTaskReport(employeeId, projectId, status);
    }
    
    @GetMapping("/employees")
    public List<EmployeeReportDTO> getEmployeeReport() {
        return reportService.getEmployeeReport();
    }
    @GetMapping("/projects")
    public List<ProjectReportDTO> getProjectReport() {
        return reportService.getProjectReport();
    }
}