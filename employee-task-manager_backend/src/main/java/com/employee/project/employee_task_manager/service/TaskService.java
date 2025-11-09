package com.employee.project.employee_task_manager.service;



import com.employee.project.employee_task_manager.entity.Task;

import java.util.List;

public interface TaskService {
    Task createTask(Task task);
    List<Task> getAllTasks();
    Task getTaskById(Long id);
    List<Task> getTasksByEmployee(Long employeeId);
    Task updateTask(Long id, Task task);
    void deleteTask(Long id);
}
