package com.employee.project.employee_task_manager.service.Impl;

import com.employee.project.employee_task_manager.entity.Employee;
import com.employee.project.employee_task_manager.repository.EmployeeRepository;
import com.employee.project.employee_task_manager.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * EmployeeServiceImpl provides business logic for managing Employee entities.
 * It acts as a bridge between the controller layer and the repository layer.
 *
 * 🧩 SOLID Principles Applied:
 * - **Single Responsibility Principle (SRP):** Handles only employee-related business operations.
 * - **Open/Closed Principle (OCP):** Can be extended with new business rules without modifying existing methods.
 * - **Liskov Substitution Principle (LSP):** Implements EmployeeService interface and can be substituted wherever it's used.
 * - **Dependency Inversion Principle (DIP):** Depends on the abstraction `EmployeeRepository`, not a concrete data source.
 *
 * 💡 Notes:
 * - Annotated with `@Service` to indicate it's a Spring-managed service component.
 * - Uses constructor injection for better testability and immutability.
 */
@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    /**
     * Constructor injection of EmployeeRepository.
     *
     * @param employeeRepository the repository used for employee persistence
     */
    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    /**
     * Saves a new or updated employee.
     *
     * @param employee the employee entity to save
     * @return the persisted Employee entity
     */
    @Override
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    /**
     * Retrieves all employees.
     *
     * @return a list of all Employee entities
     */
    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    /**
     * Retrieves an employee by ID.
     *
     * @param id the ID of the employee
     * @return the Employee entity if found
     *
     * Consider adding custom exception handling for better error messages.
     */
    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).orElseThrow();
    }

    /**
     * Deletes an employee by ID.
     *
     * @param id the ID of the employee to delete
     */
    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}
