package com.company.edabip.service;

import java.util.List;
import com.company.edabip.dto.TaskDTO;

public interface TaskService {

    String createTask(TaskDTO dto);

    List<TaskDTO> getAllTasks();

    TaskDTO getTaskById(Long id);

    String updateTask(Long id, TaskDTO dto);

    String deleteTask(Long id);

    String updateStatus(Long id, String status);
    
    List<TaskDTO> getMyTasks(String username);
}