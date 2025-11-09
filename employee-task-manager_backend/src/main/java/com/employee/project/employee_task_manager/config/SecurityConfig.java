package com.employee.project.employee_task_manager.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * SecurityConfig sets up the application's security filters and password encoding strategy.
 * It follows the Single Responsibility Principle by isolating security-related configuration.
 *
 * 🔐 SOLID Principles Applied:
 * - **Single Responsibility Principle (SRP):** This class configures Spring Security only.
 * - **Open/Closed Principle (OCP):** Easily extendable to add new endpoints or authentication mechanisms.
 * - **Dependency Inversion Principle (DIP):** Uses abstractions like `PasswordEncoder` and `SecurityFilterChain`.
 *
 * 💡 Usage:
 * - Defines which endpoints are publicly accessible.
 * - Disables default login mechanisms (form login, HTTP Basic).
 * - Provides a secure password encoder bean.
 */
@Configuration
public class SecurityConfig {

    /**
     * Configures the security filter chain for HTTP requests.
     *
     * @param http the HttpSecurity object provided by Spring Security
     * @return a configured SecurityFilterChain bean
     * @throws Exception if configuration fails
     *
     * 🔐 Security Rules:
     * - `/api/auth/**`: Publicly accessible (e.g., login, register)
     * - `/api/employees/**` and `/api/tasks/**`: Publicly accessible (can be restricted later)
     * - All other endpoints require authentication
     *
     * 🚫 Disabled Features:
     * - CSRF protection (for stateless APIs)
     * - HTTP Basic authentication
     * - Form-based login
     *
     * 🔄 Extensibility:
     * - Add JWT filters or OAuth2 config here if needed.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/employees/**", "/api/tasks/**").permitAll()
                        .anyRequest().authenticated()
                )
                .httpBasic(basic -> basic.disable())
                .formLogin(form -> form.disable());
        return http.build();
    }

    /**
     * Provides a BCrypt-based password encoder bean.
     *
     * @return a PasswordEncoder instance using BCrypt
     *
     * 🔒 Security Note:
     * BCrypt is a strong hashing algorithm suitable for password storage.
     * Can be replaced with Argon2 or other encoders if needed.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
