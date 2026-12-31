# Employee Management System

A responsive employee and department management application built with Java 21, Spring Boot 3.5.6, Spring Data JPA, Hibernate, MySQL 8 and vanilla HTML/CSS/JavaScript.

## Features
- Employee CRUD, profile view, search and filters by department/status.
- Department CRUD, manager/description, live employee counts and safe deletion checks.
- Database-driven overview and analytics: status totals, department distribution, six-month joining trend and salary statistics.
- Server-side validation, duplicate email/name protection, centralized API errors and responsive UI.
- No demo employee records are inserted. All displayed metrics come from MySQL.

## Requirements
Java 21, Maven 3.9+, MySQL 8 and VS Code (Extension Pack for Java recommended).

## Setup
1. Create the database: run `database/schema.sql` in MySQL Workbench or `mysql -u root -p < database/schema.sql`. Hibernate updates the schema for the application entities.
2. Copy `.env.example` to `.env` and set your database username/password. Spring Boot does not automatically load `.env`; set these variables in your terminal or VS Code launch configuration.
3. PowerShell example:
   ```powershell
   $env:DB_URL="jdbc:mysql://localhost:3306/employee_management_system?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
   $env:DB_USERNAME="root"
   $env:DB_PASSWORD="your_password"
   mvn spring-boot:run
   ```
4. Open `http://localhost:8080`. Frontend static files are served by Spring Boot; no separate frontend server or CORS configuration is required.

## API
- `GET/POST /api/employees`; `GET/PUT/DELETE /api/employees/{id}`. Optional filters: `q`, `departmentId`, `status`.
- `GET/POST /api/departments`; `PUT/DELETE /api/departments/{id}`.
- `GET /api/analytics`.

Employee JSON uses `name,email,phone,designation,departmentId,joiningDate,salary,status`. Status values: `ACTIVE`, `INACTIVE`, `ON_LEAVE`.

## Deployment
Set `PORT`, `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` in the hosting provider's environment settings. Use a managed MySQL instance reachable from the service. Build with `mvn clean package`; run `java -jar target/employee-management-system.jar`. Do not commit real credentials.

## Notes
The app intentionally starts with an empty database. Add departments before creating employees. A department with assigned employees cannot be deleted until those employees are reassigned.
