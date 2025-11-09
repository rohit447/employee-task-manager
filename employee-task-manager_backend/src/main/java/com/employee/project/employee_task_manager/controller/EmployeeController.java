package com.employee.project.employee_task_manager.controller;

import com.employee.project.employee_task_manager.entity.Employee;
import com.employee.project.employee_task_manager.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * EmployeeController exposes REST endpoints to manage employee data.
 * It delegates business logic to the EmployeeService, ensuring a clean separation of concerns.
 *
 * 🧩 SOLID Principles Applied:
 * - **Single Responsibility Principle (SRP):** Handles only HTTP request/response logic for employee operations.
 * - **Open/Closed Principle (OCP):** New endpoints (e.g., update, search) can be added without modifying existing ones.
 * - **Dependency Inversion Principle (DIP):** Depends on the abstraction `EmployeeService`, not its implementation.
 *
 * 🌐 Cross-Origin Setup:
 * - Allows requests from `http://localhost:4200` (typically an Angular frontend).
 *
 * 📦 Base Path:
 * - All endpoints are prefixed with `/api/employees`
 */
@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeeController {

    private final EmployeeService employeeService;

    /**
     * Constructor injection of EmployeeService.
     * Promotes immutability and testability.
     *
     * @param employeeService the service layer handling employee operations
     */
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    /**
     * Creates a new employee.
     *
     * @param employee the employee object to be saved
     * @return the saved Employee entity
     *
     * 🔄 Flow:
     * - Receives employee data from frontend
     * - Delegates to service layer for persistence
     */
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.saveEmployee(employee);
    }

    /**
     * Retrieves all employees.
     *
     * @return a list of all Employee entities
     *
     * 📦 Use Case:
     * - Displaying employee directory or dashboard
     */
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    /**
     * Retrieves a specific employee by ID.
     *
     * @param id the ID of the employee
     * @return the Employee entity with the given ID
     *
     * ⚠️ Error Handling:
     * - Consider adding exception handling if employee not found
     */
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    /**
     * Deletes an employee by ID.
     *
     * @param id the ID of the employee to delete
     *
     * 🗑️ Use Case:
     * - Admin or HR removing an employee record
     *
     * 🔐 Security Tip:
     * - Protect this endpoint with role-based access control in production
     */
    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
    }
}
