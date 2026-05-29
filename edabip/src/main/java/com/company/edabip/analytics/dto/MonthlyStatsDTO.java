package com.company.edabip.analytics.dto;

public class MonthlyStatsDTO {

    private String month;
    private long tasksCreated;
    private long tasksCompleted;
    private long projectsCreated;

    public MonthlyStatsDTO() {
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public long getTasksCreated() {
        return tasksCreated;
    }

    public void setTasksCreated(long tasksCreated) {
        this.tasksCreated = tasksCreated;
    }

    public long getTasksCompleted() {
        return tasksCompleted;
    }

    public void setTasksCompleted(long tasksCompleted) {
        this.tasksCompleted = tasksCompleted;
    }

    public long getProjectsCreated() {
        return projectsCreated;
    }

    public void setProjectsCreated(long projectsCreated) {
        this.projectsCreated = projectsCreated;
    }
}