package com.employee.project.employee_task_manager.service.Impl;

import com.employee.project.employee_task_manager.entity.Task;
import com.employee.project.employee_task_manager.repository.TaskRepository;
import com.employee.project.employee_task_manager.service.TaskService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * TaskServiceImpl provides business logic for managing Task entities.
 * It acts as a bridge between the controller layer and the repository layer.
 *
 * 📦 SOLID Principles Applied:
 * - **Single Responsibility Principle (SRP):** Handles only task-related business operations.
 * - **Open/Closed Principle (OCP):** Can be extended with new rules (e.g., validation, notifications) without modifying existing methods.
 * - **Liskov Substitution Principle (LSP):** Implements TaskService interface and can be substituted wherever it's used.
 * - **Dependency Inversion Principle (DIP):** Depends on the abstraction `TaskRepository`, not a concrete data source.
 *
 * 💡 Notes:
 * - Annotated with `@Service` to indicate it's a Spring-managed service component.
 * - Uses constructor injection for better testability and immutability.
 */
@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    /**
     * Constructor injection of TaskRepository.
     *
     * @param taskRepository the repository used for task persistence
     */
    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    /**
     * Creates a new task.
     *
     * @param task the task entity to save
     * @return the persisted Task entity
     */
    @Override
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    /**
     * Retrieves all tasks.
     *
     * @return a list of all Task entities
     */
    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    /**
     * Retrieves a task by its ID.
     *
     * @param id the ID of the task
     * @return the Task entity if found
     *
     * Consider adding custom exception handling for better error messages.
     */
    @Override
    public Task getTaskById(Long id) {
        return taskRepository.findById(id).orElseThrow();
    }

    /**
     * Retrieves all tasks assigned to a specific employee.
     *
     * @param employeeId the ID of the employee
     * @return a list of tasks assigned to the employee
     */
    @Override
    public List<Task> getTasksByEmployee(Long employeeId) {
        return taskRepository.findByAssignedToId(employeeId);
    }

    /**
     * Updates an existing task.
     *
     * @param id the ID of the task to update
     * @param updatedTask the new task data
     * @return the updated Task entity
     *
     * 🔄 Flow:
     * - Fetches existing task
     * - Updates fields with new values
     * - Saves the updated task
     *
     * Consider adding null checks or validation logic before updating.
     */
    @Override
    public Task updateTask(Long id, Task updatedTask) {
        Task existing = taskRepository.findById(id).orElseThrow();
        existing.setTitle(updatedTask.getTitle());
        existing.setDescription(updatedTask.getDescription());
        existing.setStatus(updatedTask.getStatus());
        existing.setAssignedTo(updatedTask.getAssignedTo());
        return taskRepository.save(existing);
    }

    /**
     * Deletes a task by its ID.
     *
     * @param id the ID of the task to delete
     */
    @Override
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}
