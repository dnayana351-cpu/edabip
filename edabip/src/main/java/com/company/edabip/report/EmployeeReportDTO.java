package com.company.edabip.report;

public class EmployeeReportDTO {

    private Long employeeId;
    private String employeeName;
    private String departmentName;
    private long totalTasks;
    private long completedTasks;
	public Long getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public String getDepartmentName() {
		return departmentName;
	}
	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}
	public long getTotalTasks() {
		return totalTasks;
	}
	public void setTotalTasks(long totalTasks) {
		this.totalTasks = totalTasks;
	}
	public long getCompletedTasks() {
		return completedTasks;
	}
	public void setCompletedTasks(long completedTasks) {
		this.completedTasks = completedTasks;
	}

}