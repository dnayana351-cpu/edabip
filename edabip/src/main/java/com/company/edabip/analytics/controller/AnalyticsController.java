package com.company.edabip.analytics.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.company.edabip.analytics.dto.DashboardStatsDTO;
import com.company.edabip.analytics.dto.DepartmentAnalyticsDTO;
import com.company.edabip.analytics.dto.EmployeePerformanceDTO;
import com.company.edabip.analytics.dto.MonthlyStatsDTO;
import com.company.edabip.analytics.service.AnalyticsService;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    // DASHBOARD API
    @GetMapping("/dashboard")
    public ResponseEntity<DashboardStatsDTO> getDashboardStats() {

        return ResponseEntity.ok(
                analyticsService.getDashboardStats()
        );
    }

    // EMPLOYEE PERFORMANCE API
    @GetMapping("/employees/performance")
    public ResponseEntity<List<EmployeePerformanceDTO>> getEmployeePerformance() {

        return ResponseEntity.ok(
                analyticsService.getEmployeePerformance()
        );
    }

    // DEPARTMENT ANALYTICS API
    @GetMapping("/departments")
    public ResponseEntity<List<DepartmentAnalyticsDTO>> getDepartmentAnalytics() {

        return ResponseEntity.ok(
                analyticsService.getDepartmentAnalytics()
        );
    }

    // MONTHLY STATS API
    @GetMapping("/monthly")
    public ResponseEntity<MonthlyStatsDTO> getMonthlyStats() {

        return ResponseEntity.ok(
                analyticsService.getMonthlyStats()
        );
    }
}