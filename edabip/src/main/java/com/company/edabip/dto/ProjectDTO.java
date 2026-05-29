package com.company.edabip.dto;

public class ProjectDTO {

    private Long id;

    private String name;

    private String description;

    private String status;

    private Long employeeId;

    public ProjectDTO() {
    }

    public ProjectDTO(Long id, String name, String description,
                      String status, Long employeeId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.status = status;
        this.employeeId = employeeId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }
}