\# Recruit CRM Assignment - Employee Performance Management System



A complete Spring Boot REST API for employee performance management with advanced filtering capabilities.



\## Features



\- \*\*Filter employees\*\* by performance score, department, and projects

\- \*\*Get detailed employee information\*\* including last 3 performance reviews

\- \*\*H2 in-memory database\*\* with sample data

\- \*\*RESTful API endpoints\*\* following industry standards



\## API Endpoints



\### 1. Get Filtered Employees

`GET /api/employees`



\*\*Parameters:\*\*

\- `reviewDate` (optional): Filter by performance review date (format: yyyy-MM-dd)

\- `score` (optional): Filter by performance score (1-5)

\- `departments` (optional): List of department names (supports multiple values)

\- `projects` (optional): List of project names (supports multiple values)



\### 2. Get Employee Details

`GET /api/employees/{id}`



\*\*Returns:\*\* Employee details + department + projects + last 3 performance reviews



\## Technology Stack



\- Java 11

\- Spring Boot 2.7.0

\- Spring Data JPA

\- H2 Database

\- Maven



\## Quick Start



\### Prerequisites

\- Java 11+

\- Maven 3.6+



\### Running the Application

```bash

\# Clone the repository

git clone https://github.com/YOUR\_USERNAME/recruit-crm-assignment.git

cd recruit-crm-assignment



\# Run with Maven

mvn spring-boot:run


\# Testing Endpoints

# Get employee details
curl http://localhost:8080/api/employees/1

# Filter by department
curl "http://localhost:8080/api/employees?departments=Engineering"

# Filter by performance score and date (use current date)
curl "http://localhost:8080/api/employees?reviewDate=2025-09-18&score=4"

\# Database Console

URL: http://localhost:8080/h2-console

JDBC URL: jdbc:h2:mem:testdb

Username: sa

Password: (empty)

\# Project Structure

src/main/java/com/recruitcrm/
├── domain/           # Entity classes
├── repository/       # Data access layer  
├── service/          # Business logic
└── web/              # REST controllers

