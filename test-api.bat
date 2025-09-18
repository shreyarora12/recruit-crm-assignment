@echo off
echo ====================================
echo   RECRUIT CRM ASSIGNMENT TEST SCRIPT
echo ====================================
echo.
echo PREREQUISITES:
echo - Java 11+ installed
echo - Maven 3.6+ installed
echo.
echo HOW TO RUN:
echo 1. Open command prompt in this folder
echo 2. Run: mvn spring-boot:run
echo 3. Wait for "Started RecruitCrmApplication"
echo 4. Open another terminal to test endpoints
echo.
echo TEST ENDPOINTS:
echo curl http://localhost:8080/api/employees/1
echo curl "http://localhost:8080/api/employees?departments=Engineering"
echo curl "http://localhost:8080/api/employees?reviewDate=2025-09-18&score=4"
echo.
echo H2 DATABASE CONSOLE:
echo http://localhost:8080/h2-console
echo JDBC URL: jdbc:h2:mem:testdb
echo Username: sa
echo Password: [leave empty]
echo.
echo ====================================
pause