package com.recruitcrm.web;

import com.recruitcrm.domain.Employee;
import com.recruitcrm.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    
    @Autowired
    private EmployeeService employeeService;
    
    @GetMapping
    public ResponseEntity<List<Employee>> getEmployees(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate reviewDate,
            @RequestParam(required = false) Integer score,
            @RequestParam(required = false) List<String> departments,
            @RequestParam(required = false) List<String> projects) {
        
        List<Employee> employees = employeeService.getEmployeesWithFilters(
            reviewDate, score, departments, projects);
        
        return ResponseEntity.ok(employees);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeDetails(@PathVariable Long id) {
        Employee employee = employeeService.getEmployeeDetails(id);
        
        if (employee == null) {
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(employee);
    }
}