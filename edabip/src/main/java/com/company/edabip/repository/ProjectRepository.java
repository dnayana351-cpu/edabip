package com.company.edabip.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.edabip.entity.Project;

public interface ProjectRepository
        extends JpaRepository<Project, Long> {
	
	List<Project> findByEmployeeUserId(Long userId);

}