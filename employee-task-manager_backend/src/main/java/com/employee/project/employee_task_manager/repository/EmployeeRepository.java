package com.employee.project.employee_task_manager.repository;

import com.employee.project.employee_task_manager.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * EmployeeRepository provides CRUD operations for the Employee entity using Spring Data JPA.
 *
 * 🧩 SOLID Principles Applied:
 * - **Single Responsibility Principle (SRP):** This interface only handles data access for Employee entities.
 * - **Open/Closed Principle (OCP):** Can be extended with custom query methods without modifying existing ones.
 * - **Dependency Inversion Principle (DIP):** Higher-level services depend on this abstraction, not a concrete implementation.
 *
 * 💡 Notes:
 * - Inherits methods like save(), findById(), findAll(), deleteById() from JpaRepository.
 * - Can be extended with custom queries like `findByEmail(String email)` if needed.
 */
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
