CREATE DATABASE IF NOT EXISTS employee_management_system CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE employee_management_system;
CREATE TABLE IF NOT EXISTS departments (id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,name VARCHAR(100) NOT NULL UNIQUE,description VARCHAR(500),manager VARCHAR(100));
CREATE TABLE IF NOT EXISTS employees (id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,name VARCHAR(100) NOT NULL,email VARCHAR(150) NOT NULL UNIQUE,phone VARCHAR(20) NOT NULL,designation VARCHAR(100) NOT NULL,department_id BIGINT NOT NULL,joining_date DATE NOT NULL,salary DECIMAL(12,2) NOT NULL,status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',CONSTRAINT fk_employee_department FOREIGN KEY (department_id) REFERENCES departments(id));
CREATE INDEX idx_employee_department ON employees(department_id);
CREATE INDEX idx_employee_status ON employees(status);
