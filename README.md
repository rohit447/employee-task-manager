# 🧠 Employee Task Manager  
_A Full-Stack Project built with Spring Boot (Backend) and Angular 20 (Frontend)_

---

## 🚀 Tech Stack
**Backend**
- Spring Boot 3.5.7  
- Spring Security (JWT Auth)  
- Hibernate + JPA + MySQL  
- SOLID principles used for maintainability

**Frontend**
- Angular 20.2.0  
- TypeScript + RxJS  
- Standalone Components + HttpInterceptor for JWT  
- Responsive UI (login, register, employee & task modules)

---

## ⚙️ Setup Instructions

### 🧱 Backend (Spring Boot)
1. Import project in IntelliJ / VS Code / STS  
2. Configure MySQL in `application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/employee_task_manager
   spring.datasource.username=root
   spring.datasource.password=yourpassword
   spring.jpa.hibernate.ddl-auto=update
# EmployeeTask
