package com.company.edabip.report;

import java.util.List;

public interface ReportService {

    List<TaskReportDTO> getTaskReport(Long employeeId, Long projectId, String status);
    
    List<EmployeeReportDTO> getEmployeeReport();
    
    List<ProjectReportDTO> getProjectReport();
}