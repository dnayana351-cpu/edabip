package com.company.edabip.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.company.edabip.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
	
	List<Task> findByEmployeeId(Long employeeId);
	
	List<Task> findByEmployeeUserId(Long userId);




	
}