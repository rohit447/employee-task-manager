package com.employee.project.employee_task_manager.service;

import com.employee.project.employee_task_manager.entity.User;
import com.employee.project.employee_task_manager.repository.UserRepository;
import com.employee.project.employee_task_manager.config.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * AuthService handles user registration and login logic.
 * It integrates password encoding and JWT token generation for secure authentication.
 *
 * 🔐 SOLID Principles Applied:
 * - **Single Responsibility Principle (SRP):** Focused solely on authentication-related business logic.
 * - **Open/Closed Principle (OCP):** Easily extendable for features like password reset, token refresh, or multi-factor auth.
 * - **Liskov Substitution Principle (LSP):** Can be subclassed or mocked for testing without breaking functionality.
 * - **Dependency Inversion Principle (DIP):** Depends on abstractions like `UserRepository`, `PasswordEncoder`, and `JwtUtil`.
 *
 * 💡 Notes:
 * - Annotated with `@Service` to be managed by Spring's dependency injection.
 * - Uses constructor injection for better testability and immutability.
 */
@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    /**
     * Constructor injection of dependencies.
     *
     * @param userRepository handles user persistence
     * @param passwordEncoder securely hashes passwords
     * @param jwtUtil generates JWT tokens for authenticated users
     */
    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    /**
     * Registers a new user by encoding their password and saving to the database.
     *
     * @param user the user entity containing registration details
     * @return the saved User entity
     *
     * 🔄 Flow:
     * - Encodes the raw password
     * - Saves the user to the database
     * - Logs the process (consider replacing with proper logging in production)
     */
    public User register(User user) {
        System.out.println("Encoding password for: " + user.getUsername());
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User saved = userRepository.save(user);
        System.out.println(" User saved with id: " + saved.getId());
        return saved;
    }

    /**
     * Authenticates a user and returns a JWT token if credentials are valid.
     *
     * @param username the username provided during login
     * @param password the raw password to validate
     * @return a JWT token string if authentication succeeds
     *
     * 🔐 Security Flow:
     * - Fetches user by username
     * - Validates password using encoder
     * - Generates JWT token upon success
     *
     * Error Handling:
     * - Throws RuntimeException for invalid credentials or missing user
     * - Consider replacing with custom exceptions and proper error responses
     */
    public String login(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        return jwtUtil.generateToken(username);
    }
}
