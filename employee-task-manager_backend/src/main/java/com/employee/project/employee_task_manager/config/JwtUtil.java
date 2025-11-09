package com.employee.project.employee_task_manager.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

/**
 * JwtUtil is a utility class responsible for generating and validating JWT (JSON Web Tokens).
 * It encapsulates all token-related logic, ensuring separation of concerns and adherence to SOLID principles.
 *
 * 🔒 SOLID Principles Applied:
 * - **Single Responsibility Principle (SRP):** This class only handles JWT operations — generation and extraction.
 * - **Open/Closed Principle (OCP):** Easily extendable for custom claims or token types without modifying core logic.
 * - **Liskov Substitution Principle (LSP):** Can be subclassed if needed without breaking functionality.
 * - **Interface Segregation Principle (ISP):** Not directly applicable here, but this utility can be abstracted via an interface if needed.
 * - **Dependency Inversion Principle (DIP):** Uses abstraction (`Key`) and avoids tight coupling with implementation details.
 *
 * 💡 Usage:
 * - Inject this component wherever token generation or validation is required.
 * - Ideal for authentication filters, login services, and token-based authorization.
 */
@Component
public class JwtUtil {

    /**
     * Secret key used to sign JWT tokens using HMAC SHA-256 algorithm.
     * Automatically generated using JJWT's secure key generator.
     *
     * 🔐 Security Note:
     * For production, consider externalizing this key to a secure vault or environment variable.
     */
    private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    /**
     * Token expiration time in milliseconds (1 hour).
     *
     * ⏱️ Configurability:
     * Can be moved to application.properties for dynamic configuration.
     */
    private final long expiration = 1000 * 60 * 60; // 1 hour

    /**
     * Generates a JWT token for the given username.
     *
     * @param username the subject for whom the token is generated
     * @return a signed JWT token string
     *
     * 📦 Token Structure:
     * - Subject: username
     * - IssuedAt: current timestamp
     * - Expiration: current + 1 hour
     * - Signature: HMAC SHA-256
     *
     * 🔄 Extensibility:
     * You can add custom claims here using `.claim("key", value)`
     */
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(key)
                .compact();
    }

    /**
     * Extracts the username (subject) from a given JWT token.
     *
     * @param token the JWT token string
     * @return the subject (username) embedded in the token
     *
     * ⚠️ Assumption:
     * Token must be valid and signed with the same key used during generation.
     *
     * 🔍 Validation:
     * This method does not check for expiration or other claims — use additional checks if needed.
     */
    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}
