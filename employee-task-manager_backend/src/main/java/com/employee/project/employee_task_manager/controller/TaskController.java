package com.employee.project.employee_task_manager.controller;

import com.employee.project.employee_task_manager.entity.Task;
import com.employee.project.employee_task_manager.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * TaskController exposes REST endpoints to manage tasks assigned to employees.
 * It delegates business logic to the TaskService, ensuring clean separation of concerns.
 *
 * 📦 SOLID Principles Applied:
 * - **Single Responsibility Principle (SRP):** Handles only HTTP request/response logic for task operations.
 * - **Open/Closed Principle (OCP):** Easily extendable for new endpoints like task status updates or filtering.
 * - **Dependency Inversion Principle (DIP):** Depends on the abstraction `TaskService`, not its implementation.
 *
 * 🌐 Cross-Origin Setup:
 * - Allows requests from `http://localhost:4200` (typically an Angular frontend).
 *
 * 📦 Base Path:
 * - All endpoints are prefixed with `/api/tasks`
 */
@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:4200")
public class TaskController {

    private final TaskService taskService;

    /**
     * Constructor injection of TaskService.
     * Promotes immutability and testability.
     *
     * @param taskService the service layer handling task operations
     */
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    /**
     * Creates a new task.
     *
     * @param task the task object to be saved
     * @return the saved Task entity
     *
     * 🔄 Flow:
     * - Receives task data from frontend
     * - Delegates to service layer for persistence
     */
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskService.createTask(task);
    }

    /**
     * Retrieves all tasks.
     *
     * @return a list of all Task entities
     *
     * 📦 Use Case:
     * - Displaying task dashboard or admin view
     */
    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    /**
     * Retrieves a specific task by ID.
     *
     * @param id the ID of the task
     * @return the Task entity with the given ID
     *
     * ⚠️ Error Handling:
     * - Consider adding exception handling if task not found
     */
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }

    /**
     * Retrieves all tasks assigned to a specific employee.
     *
     * @param employeeId the ID of the employee
     * @return a list of tasks assigned to the employee
     *
     * 📦 Use Case:
     * - Employee dashboard or manager view
     */
    @GetMapping("/employee/{employeeId}")
    public List<Task> getTasksByEmployee(@PathVariable Long employeeId) {
        return taskService.getTasksByEmployee(employeeId);
    }

    /**
     * Updates an existing task.
     *
     * @param id the ID of the task to update
     * @param task the updated task data
     * @return the updated Task entity
     *
     * 🔄 Flow:
     * - Receives updated task data
     * - Delegates to service layer for update
     */
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    /**
     * Deletes a task by ID.
     *
     * @param id the ID of the task to delete
     *
     * 🗑️ Use Case:
     * - Admin or manager removing a task
     *
     * 🔐 Security Tip:
     * - Protect this endpoint with role-based access control in production
     */
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }
}
