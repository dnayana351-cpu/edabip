package com.company.edabip.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.company.edabip.dto.TaskDTO;
import com.company.edabip.entity.Employee;
import com.company.edabip.entity.Project;
import com.company.edabip.entity.Task;
import com.company.edabip.entity.User;
import com.company.edabip.repository.EmployeeRepository;
import com.company.edabip.repository.ProjectRepository;
import com.company.edabip.repository.TaskRepository;
import com.company.edabip.repository.UserRepository;
import com.company.edabip.service.TaskService;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private UserRepository userRepository;

    @Override
    public String createTask(TaskDTO dto) {

        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project Not Found"));

        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));

        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus());
        task.setProject(project);
        task.setEmployee(employee);

        taskRepository.save(task);

        return "Task Created Successfully";
    }

    @Override
    public List<TaskDTO> getAllTasks() {

        List<Task> tasks = taskRepository.findAll();
        List<TaskDTO> list = new ArrayList<>();

        for (Task t : tasks) {
            TaskDTO dto = new TaskDTO();
            dto.setId(t.getId());
            dto.setTitle(t.getTitle());
            dto.setDescription(t.getDescription());
            dto.setStatus(t.getStatus());
            dto.setProjectId(t.getProject().getId());
            dto.setEmployeeId(t.getEmployee().getId());
            list.add(dto);
        }

        return list;
    }

    @Override
    public TaskDTO getTaskById(Long id) {

        Task t = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task Not Found"));

        TaskDTO dto = new TaskDTO();
        dto.setId(t.getId());
        dto.setTitle(t.getTitle());
        dto.setDescription(t.getDescription());
        dto.setStatus(t.getStatus());
        dto.setProjectId(t.getProject().getId());
        dto.setEmployeeId(t.getEmployee().getId());

        return dto;
    }

    @Override
    public String updateTask(Long id, TaskDTO dto) {

        Task t = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task Not Found"));

        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project Not Found"));

        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));

        t.setTitle(dto.getTitle());
        t.setDescription(dto.getDescription());
        t.setStatus(dto.getStatus());
        t.setProject(project);
        t.setEmployee(employee);

        taskRepository.save(t);

        return "Task Updated Successfully";
    }

    @Override
    public String deleteTask(Long id) {
        taskRepository.deleteById(id);
        return "Task Deleted Successfully";
    }

    // ✅ EMPLOYEE STATUS UPDATE ONLY
    @Override
    public String updateStatus(Long id, String status) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task Not Found"));

        task.setStatus(status);
        taskRepository.save(task);

        return "Status Updated Successfully";
    }
    @Override
    public List<TaskDTO> getMyTasks(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("User Not Found"));

        List<Task> tasks =
                taskRepository.findByEmployeeUserId(user.getId());

        List<TaskDTO> list = new ArrayList<>();

        for (Task t : tasks) {

            TaskDTO dto = new TaskDTO();

            dto.setId(t.getId());
            dto.setTitle(t.getTitle());
            dto.setDescription(t.getDescription());
            dto.setStatus(t.getStatus());

            dto.setProjectId(
                    t.getProject().getId());

            dto.setEmployeeId(
                    t.getEmployee().getId());

            list.add(dto);
        }

        return list;
    }
}