package com.employee.project.employee_task_manager.repository;

import com.employee.project.employee_task_manager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * UserRepository provides CRUD operations and custom queries for the User entity using Spring Data JPA.
 *
 * 🔐 SOLID Principles Applied:
 * - **Single Responsibility Principle (SRP):** Handles only data access logic for User entities.
 * - **Open/Closed Principle (OCP):** Easily extendable with additional query methods without modifying existing ones.
 * - **Dependency Inversion Principle (DIP):** Higher-level services depend on this abstraction, not a concrete implementation.
 *
 * 💡 Notes:
 * - Inherits methods like save(), findById(), findAll(), deleteById() from JpaRepository.
 * - Includes a custom query method to fetch users by username — useful for login and authentication.
 */
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Retrieves a user by their username.
     *
     * @param username the username to search for
     * @return an Optional containing the User if found, or empty if not
     *
     * 🔍 Use Case:
     * - Authentication flow during login
     * - Checking for duplicate usernames during registration
     */
    Optional<User> findByUsername(String username);
}
