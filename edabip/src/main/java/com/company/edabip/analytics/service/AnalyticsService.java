package com.company.edabip.analytics.service;

import java.util.List;

import com.company.edabip.analytics.dto.DashboardStatsDTO;
import com.company.edabip.analytics.dto.MonthlyStatsDTO;
import com.company.edabip.analytics.dto.EmployeePerformanceDTO;
import com.company.edabip.analytics.dto.DepartmentAnalyticsDTO;

public interface AnalyticsService {

    DashboardStatsDTO getDashboardStats();
    
    List<EmployeePerformanceDTO> getEmployeePerformance();

    List<DepartmentAnalyticsDTO> getDepartmentAnalytics();

    MonthlyStatsDTO getMonthlyStats();
}