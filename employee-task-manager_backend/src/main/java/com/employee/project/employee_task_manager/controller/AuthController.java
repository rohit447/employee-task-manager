package com.employee.project.employee_task_manager.controller;

import com.employee.project.employee_task_manager.entity.User;
import com.employee.project.employee_task_manager.service.AuthService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * AuthController handles authentication-related HTTP requests such as user registration and login.
 * It delegates business logic to the AuthService, maintaining separation of concerns.
 *
 * 🔐 SOLID Principles Applied:
 * - **Single Responsibility Principle (SRP):** This controller only handles HTTP endpoints for authentication.
 * - **Open/Closed Principle (OCP):** New endpoints (e.g., password reset, token refresh) can be added without modifying existing logic.
 * - **Dependency Inversion Principle (DIP):** Depends on the abstraction `AuthService`, not its implementation.
 *
 * 🌐 Cross-Origin Setup:
 * - Allows requests from `http://localhost:4200` (typically Angular frontend during development).
 *
 * 📦 Base Path:
 * - All endpoints are prefixed with `/api/auth`
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthService authService;

    /**
     * Constructor injection of AuthService.
     * Promotes immutability and testability.
     *
     * @param authService the authentication service to delegate logic to
     */
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * Registers a new user.
     *
     * @param user the user object containing registration details
     * @return the saved User entity
     *
     * 🔄 Flow:
     * - Receives user data from frontend
     * - Logs the username for debugging
     * - Delegates to AuthService for persistence
     *
     * ⚠️ Note:
     * - Consider removing `System.out.println` in production or replacing with a logger.
     */
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        System.out.println("Register request received for: " + user.getUsername());
        return authService.register(user);
    }

    /**
     * Authenticates a user and returns a JWT token.
     *
     * @param request a map containing "username" and "password"
     * @return a map with a single key "token" containing the JWT string
     *
     * 🔄 Flow:
     * - Extracts credentials from request
     * - Delegates to AuthService for authentication
     * - Returns token to frontend for storage and future requests
     *
     * 🔒 Security Tip:
     * - Ensure HTTPS is used in production to protect credentials.
     */
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> request) {
        String token = authService.login(request.get("username"), request.get("password"));
        return Map.of("token", token);
    }
}
