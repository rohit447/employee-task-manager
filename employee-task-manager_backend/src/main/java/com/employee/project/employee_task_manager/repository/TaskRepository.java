package com.employee.project.employee_task_manager.repository;

import com.employee.project.employee_task_manager.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * TaskRepository provides CRUD operations and custom queries for the Task entity using Spring Data JPA.
 *
 * 📦 SOLID Principles Applied:
 * - **Single Responsibility Principle (SRP):** Handles only data access logic for Task entities.
 * - **Open/Closed Principle (OCP):** Easily extendable with additional query methods without modifying existing ones.
 * - **Dependency Inversion Principle (DIP):** Higher-level services depend on this abstraction, not a concrete implementation.
 *
 * 💡 Notes:
 * - Inherits methods like save(), findById(), findAll(), deleteById() from JpaRepository.
 * - Includes a custom query method to fetch tasks assigned to a specific employee.
 */
public interface TaskRepository extends JpaRepository<Task, Long> {

    /**
     * Retrieves all tasks assigned to a specific employee by their ID.
     *
     * @param employeeId the ID of the employee
     * @return a list of tasks assigned to the given employee
     *
     * 🔍 Use Case:
     * - Employee dashboard or manager view showing assigned tasks
     */
    List<Task> findByAssignedToId(Long employeeId);
}
